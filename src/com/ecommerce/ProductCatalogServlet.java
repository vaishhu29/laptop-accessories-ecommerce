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
 * ProductCatalogServlet provides an API endpoint to retrieve all available 
 * laptop accessories from the inventory.
 */
public class ProductCatalogServlet extends HttpServlet {
    
    private static final Logger logger = Logger.getLogger(ProductCatalogServlet.class.getName());
    private final Gson jsonSerializer = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Prepare Response Headers
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        PrintWriter out = response.getWriter();

        try (Connection connection = DatabaseManager.createConnection()) {
            
            String query = "SELECT id, name, description, price, stock_quantity, image_url, category FROM products";
            PreparedStatement pstmt = connection.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            
            List<Map<String, Object>> productCatalog = new ArrayList<>();
            
            while (rs.next()) {
                Map<String, Object> product = new HashMap<>();
                product.put("id", rs.getInt("id"));
                product.put("name", rs.getString("name"));
                product.put("description", rs.getString("description"));
                product.put("price", rs.getDouble("price"));
                product.put("stockStatus", rs.getInt("stock_quantity") > 0 ? "In Stock" : "Out of Stock");
                product.put("imageUrl", rs.getString("image_url"));
                product.put("category", rs.getString("category"));
                
                productCatalog.add(product);
            }
            
            // Return JSON response
            out.print(jsonSerializer.toJson(productCatalog));
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error fetching product catalog", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"System was unable to retrieve the inventory list.\"}");
        }
    }
}
