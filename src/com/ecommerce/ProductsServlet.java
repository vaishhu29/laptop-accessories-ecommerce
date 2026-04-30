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
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet to handle product-related data requests.
 */
public class ProductsServlet extends HttpServlet {
    private final Gson jsonParser = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set response headers for JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        PrintWriter writer = response.getWriter();

        try (Connection dbConnection = DB.getConnection()) {
            // Fetch all products from the database
            String sqlQuery = "SELECT * FROM products";
            PreparedStatement statement = dbConnection.prepareStatement(sqlQuery);
            ResultSet resultSet = statement.executeQuery();
            
            List<Map<String, Object>> productList = new ArrayList<>();
            
            while (resultSet.next()) {
                Map<String, Object> productData = new HashMap<>();
                productData.put("id", resultSet.getInt("id"));
                productData.put("name", resultSet.getString("name"));
                productData.put("description", resultSet.getString("description"));
                productData.put("price", resultSet.getDouble("price"));
                productData.put("stockQuantity", resultSet.getInt("stock_quantity"));
                productData.put("imageUrl", resultSet.getString("image_url"));
                productData.put("category", resultSet.getString("category"));
                
                productList.add(productData);
            }
            
            // Send the list back as a JSON string
            writer.print(this.jsonParser.toJson(productList));
            
        } catch (Exception error) {
            // Handle any database or server errors gracefully
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "We encountered an issue while fetching the products. Please try again later.");
            errorResponse.put("debugInfo", error.getMessage());
            
            writer.print(this.jsonParser.toJson(errorResponse));
        }
    }
}
