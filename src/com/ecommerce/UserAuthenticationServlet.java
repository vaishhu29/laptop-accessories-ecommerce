package com.ecommerce;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * UserAuthenticationServlet handles the secure login and registration of users.
 */
public class UserAuthenticationServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(UserAuthenticationServlet.class.getName());
    private final Gson jsonProcessor = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        String endpoint = request.getPathInfo(); // "/login" or "/register"
        String rawJson = request.getReader().lines().collect(Collectors.joining());
        Map<String, String> credentials = jsonProcessor.fromJson(rawJson, Map.class);
        
        try (Connection connection = DatabaseManager.createConnection()) {
            if ("/login".equals(endpoint)) {
                processUserLogin(credentials, connection, response, out);
            } else if ("/register".equals(endpoint)) {
                processUserRegistration(credentials, connection, out);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Authentication process failure", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Authentication services are temporarily down.\"}");
        }
    }

    private void processUserLogin(Map<String, String> creds, Connection conn, HttpServletResponse resp, PrintWriter out) throws Exception {
        String sql = "SELECT username, email, full_name, role FROM users WHERE username=? AND password=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, creds.get("username"));
        pstmt.setString(2, creds.get("password"));
        
        ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            Map<String, String> sessionData = new HashMap<>();
            sessionData.put("username", rs.getString("username"));
            sessionData.put("fullName", rs.getString("full_name"));
            sessionData.put("email", rs.getString("email"));
            sessionData.put("role", rs.getString("role"));
            
            out.print(jsonProcessor.toJson(sessionData));
        } else {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.print("{\"error\": \"Incorrect username or security key.\"}");
        }
    }

    private void processUserRegistration(Map<String, String> data, Connection conn, PrintWriter out) throws Exception {
        String sql = "INSERT INTO users (username, password, email, full_name) VALUES (?,?,?,?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, data.get("username"));
        pstmt.setString(2, data.get("password"));
        pstmt.setString(3, data.get("email"));
        pstmt.setString(4, data.get("fullName"));
        
        pstmt.executeUpdate();
        out.print("{\"success\": true, \"message\": \"User identity established successfully.\"}");
    }
}
