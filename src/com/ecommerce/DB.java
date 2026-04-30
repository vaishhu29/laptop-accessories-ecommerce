package com.ecommerce;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Utility class to manage connections to the MySQL server.
 */
public class DB {
    // Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/laptop_accessories_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    /**
     * Establishes and returns a connection to the MySQL database.
     * @return Connection object
     * @throws SQLException if a database access error occurs
     * @throws ClassNotFoundException if the JDBC driver is not found
     */
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load the MySQL JDBC Driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Return a new connection instance
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
