package com.ecommerce;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * AnalyticsServiceServlet provides deep market insights and data analysis 
 * based on sales and inventory data for administrative decision making.
 */
public class AnalyticsServiceServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(AnalyticsServiceServlet.class.getName());
    private final Gson jsonGenerator = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        try (Connection connection = DatabaseManager.createConnection()) {
            
            Map<String, Object> analyticsData = new HashMap<>();
            
            // 1. Sales by Category (Data Distribution)
            analyticsData.put("categoryPerformance", getCategoryPerformance(connection));
            
            // 2. Inventory Health (Stock Analysis)
            analyticsData.put("inventoryMetrics", getInventoryMetrics(connection));
            
            // 3. Recent Revenue (Trend Analysis)
            analyticsData.put("revenueTrends", getRevenueTrends(connection));

            // 4. Top Selling Units
            analyticsData.put("topPerformers", getTopPerformers(connection));

            out.print(jsonGenerator.toJson(analyticsData));
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Analytics engine failure", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Analytics engine is currently recalibrating.\"}");
        }
    }

    private List<Map<String, Object>> getCategoryPerformance(Connection conn) throws Exception {
        String sql = "SELECT category, COUNT(*) as unit_count FROM products GROUP BY category";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Map<String, Object>> results = new ArrayList<>();
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("category", rs.getString("category"));
            row.put("units", rs.getInt("unit_count"));
            results.add(row);
        }
        return results;
    }

    private Map<String, Object> getInventoryMetrics(Connection conn) throws Exception {
        String sql = "SELECT COUNT(*) as total_units, SUM(stock_quantity) as total_stock, AVG(price) as avg_price FROM products";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        Map<String, Object> metrics = new HashMap<>();
        if (rs.next()) {
            metrics.put("totalSKUs", rs.getInt("total_units"));
            metrics.put("stockDepth", rs.getInt("total_stock"));
            metrics.put("avgMarketPrice", Math.round(rs.getDouble("avg_price") * 100.0) / 100.0);
        }
        return metrics;
    }

    private List<Map<String, Object>> getRevenueTrends(Connection conn) throws Exception {
        String sql = "SELECT DATE(order_date) as day, SUM(total_amount) as daily_revenue FROM orders GROUP BY DATE(order_date) LIMIT 7";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Map<String, Object>> trends = new ArrayList<>();
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("date", rs.getString("day"));
            row.put("revenue", rs.getDouble("daily_revenue"));
            trends.add(row);
        }
        return trends;
    }

    private List<Map<String, Object>> getTopPerformers(Connection conn) throws Exception {
        String sql = "SELECT product_name, COUNT(*) as sales_count FROM order_items GROUP BY product_name ORDER BY sales_count DESC LIMIT 5";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<Map<String, Object>> top = new ArrayList<>();
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("name", rs.getString("product_name"));
            row.put("sold", rs.getInt("sales_count"));
            top.add(row);
        }
        return top;
    }
}
