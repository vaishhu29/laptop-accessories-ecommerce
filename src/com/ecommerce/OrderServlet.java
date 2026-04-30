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
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet for processing shopping orders and retrieving order history.
 */
public class OrderServlet extends HttpServlet {
    private final Gson jsonParser = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String activeUser = request.getParameter("username");
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();

        try (Connection dbConnection = DB.getConnection()) {
            // Admins can see all orders, users see only theirs
            String sqlQuery = (activeUser == null || "admin".equals(activeUser)) 
                             ? "SELECT * FROM orders ORDER BY order_date DESC" 
                             : "SELECT * FROM orders WHERE username=? ORDER BY order_date DESC";
            
            PreparedStatement statement = dbConnection.prepareStatement(sqlQuery);
            if (activeUser != null && !"admin".equals(activeUser)) {
                statement.setString(1, activeUser);
            }
            
            ResultSet results = statement.executeQuery();
            List<Map<String, Object>> orderHistory = new ArrayList<>();
            
            while (results.next()) {
                Map<String, Object> order = new HashMap<>();
                order.put("orderId", results.getInt("id"));
                order.put("customer", results.getString("username"));
                order.put("totalAmount", results.getDouble("total_amount"));
                order.put("orderDate", results.getTimestamp("order_date").toString());
                order.put("status", results.getString("status"));
                orderHistory.add(order);
            }
            
            writer.print(jsonParser.toJson(orderHistory));
            
        } catch (Exception error) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            writer.print("{\"message\":\"Could not retrieve order logs.\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String jsonPayload = request.getReader().lines().collect(Collectors.joining());
        Map<String, Object> orderData = jsonParser.fromJson(jsonPayload, Map.class);
        
        String username = (String) orderData.get("username");
        Double total = (Double) orderData.get("total");
        List<Map<String, Object>> purchasedItems = (List<Map<String, Object>>) orderData.get("items");
        
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();

        try (Connection dbConnection = DB.getConnection()) {
            // Using a transaction to ensure both order and items are saved together
            dbConnection.setAutoCommit(false);
            
            try {
                // Step 1: Create the Main Order record
                String orderSql = "INSERT INTO orders (username, total_amount) VALUES (?,?)";
                PreparedStatement orderStmt = dbConnection.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
                orderStmt.setString(1, username);
                orderStmt.setDouble(2, total);
                orderStmt.executeUpdate();
                
                ResultSet generatedKeys = orderStmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int newOrderId = generatedKeys.getInt(1);
                    
                    // Step 2: Create individual Order Item records
                    String itemSql = "INSERT INTO order_items (order_id, product_name, price) VALUES (?,?,?)";
                    PreparedStatement itemStmt = dbConnection.prepareStatement(itemSql);
                    
                    for (Map<String, Object> item : purchasedItems) {
                        itemStmt.setInt(1, newOrderId);
                        itemStmt.setString(2, (String) item.get("name"));
                        itemStmt.setDouble(3, (Double) item.get("price"));
                        itemStmt.addBatch();
                    }
                    itemStmt.executeBatch();
                }
                
                dbConnection.commit();
                writer.print("{\"success\":true, \"message\":\"Order processed successfully!\"}");
                
            } catch (Exception error) {
                dbConnection.rollback();
                throw error;
            }
        } catch (Exception error) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            writer.print("{\"message\":\"Failed to process the order.\"}");
        }
    }
}
