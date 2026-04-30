package com.ecommerce;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

/**
 * DatabaseManager handles the lifecycle of the MySQL database connection.
 * It follows the Singleton-like pattern for connection retrieval.
 */
public class DatabaseManager {
    
    private static final Logger logger = Logger.getLogger(DatabaseManager.class.getName());

    // Database Configuration Constants
    private static final String DB_URL = "jdbc:mysql://localhost:3306/laptop_accessories_db?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    /**
     * Initializes the JDBC driver and establishes a connection.
     * 
     * @return A valid Connection object to the MySQL database.
     * @throws SQLException If the connection fails.
     * @throws ClassNotFoundException If the JDBC driver is missing.
     */
    public static Connection createConnection() throws SQLException, ClassNotFoundException {
        try {
            // Register MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Attempt to establish connection
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
        } catch (ClassNotFoundException e) {
            logger.severe("MySQL JDBC Driver not found in the classpath!");
            throw e;
        } catch (SQLException e) {
            logger.severe("Failed to connect to the database at " + DB_URL);
            throw e;
        }
    }
}
