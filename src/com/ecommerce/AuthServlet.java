package com.ecommerce;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet for managing user login and account registration.
 */
public class AuthServlet extends HttpServlet {
    private final Gson jsonParser = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();
        
        // Determine if we are logging in or registering
        String actionPath = request.getPathInfo();
        
        // Read the JSON body from the request
        String requestBody = request.getReader().lines().collect(Collectors.joining());
        Map<String, String> inputData = jsonParser.fromJson(requestBody, Map.class);
        
        try (Connection dbConnection = DB.getConnection()) {
            if ("/login".equals(actionPath)) {
                handleUserLogin(inputData, dbConnection, response, writer);
            } else if ("/register".equals(actionPath)) {
                handleUserRegistration(inputData, dbConnection, writer);
            }
        } catch (Exception error) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            writer.print("{\"message\":\"Authentication service is currently unavailable.\"}");
        }
    }

    private void handleUserLogin(Map<String, String> data, Connection conn, HttpServletResponse resp, PrintWriter out) throws Exception {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, data.get("username"));
        stmt.setString(2, data.get("password"));
        
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            Map<String, String> userProfile = new HashMap<>();
            userProfile.put("username", rs.getString("username"));
            userProfile.put("email", rs.getString("email"));
            userProfile.put("fullName", rs.getString("full_name"));
            userProfile.put("role", rs.getString("role"));
            
            out.print(jsonParser.toJson(userProfile));
        } else {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.print("{\"message\":\"The username or password you entered is incorrect.\"}");
        }
    }

    private void handleUserRegistration(Map<String, String> data, Connection conn, PrintWriter out) throws Exception {
        String sql = "INSERT INTO users (username, password, email, full_name) VALUES (?,?,?,?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, data.get("username"));
        stmt.setString(2, data.get("password"));
        stmt.setString(3, data.get("email"));
        stmt.setString(4, data.get("fullName"));
        
        stmt.executeUpdate();
        out.print("{\"success\":true, \"message\":\"Welcome to the community! Your account is ready.\"}");
    }
}
