package com.ecommerce;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * LogisticsManagementServlet handles order creation and historical logs retrieval.
 */
public class LogisticsManagementServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(LogisticsManagementServlet.class.getName());
    private final Gson jsonParser = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String requester = request.getParameter("username");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        try (Connection connection = DatabaseManager.createConnection()) {
            // Logic: Admins see the full grid, users see their personal deployment history.
            String query = (requester == null || "admin".equals(requester)) 
                          ? "SELECT * FROM orders ORDER BY order_date DESC" 
                          : "SELECT * FROM orders WHERE username=? ORDER BY order_date DESC";
            
            PreparedStatement pstmt = connection.prepareStatement(query);
            if (requester != null && !"admin".equals(requester)) {
                pstmt.setString(1, requester);
            }
            
            ResultSet rs = pstmt.executeQuery();
            List<Map<String, Object>> logs = new ArrayList<>();
            
            while (rs.next()) {
                Map<String, Object> log = new HashMap<>();
                log.put("trackingId", "X-LOG_00" + rs.getInt("id"));
                log.put("customer", rs.getString("username"));
                log.put("totalValue", rs.getDouble("total_amount"));
                log.put("timestamp", rs.getTimestamp("order_date").toString());
                log.put("status", rs.getString("status"));
                logs.add(log);
            }
            
            out.print(jsonParser.toJson(logs));
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Logistics retrieval failure", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Could not retrieve the logistics database.\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String payload = request.getReader().lines().collect(Collectors.joining());
        Map<String, Object> orderRequest = jsonParser.fromJson(payload, Map.class);
        
        String user = (String) orderRequest.get("username");
        Double val = (Double) orderRequest.get("total");
        List<Map<String, Object>> items = (List<Map<String, Object>>) orderRequest.get("items");
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        try (Connection connection = DatabaseManager.createConnection()) {
            connection.setAutoCommit(false);
            
            try {
                // Step 1: Create Master Deployment Entry
                String orderSql = "INSERT INTO orders (username, total_amount) VALUES (?,?)";
                PreparedStatement oStmt = connection.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
                oStmt.setString(1, user);
                oStmt.setDouble(2, val);
                oStmt.executeUpdate();
                
                ResultSet keys = oStmt.getGeneratedKeys();
                if (keys.next()) {
                    int orderId = keys.getInt(1);
                    
                    // Step 2: Populate Itemized Logistics
                    String itemSql = "INSERT INTO order_items (order_id, product_name, price) VALUES (?,?,?)";
                    PreparedStatement iStmt = connection.prepareStatement(itemSql);
                    
                    for (Map<String, Object> item : items) {
                        iStmt.setInt(1, orderId);
                        iStmt.setString(2, (String) item.get("name"));
                        iStmt.setDouble(3, (Double) item.get("price"));
                        iStmt.addBatch();
                    }
                    iStmt.executeBatch();
                }
                
                connection.commit();
                out.print("{\"success\": true, \"message\": \"Hardware deployment authorized.\"}");
                
            } catch (Exception e) {
                connection.rollback();
                throw e;
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to authorize deployment", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Logistics authorization failed.\"}");
        }
    }
}
