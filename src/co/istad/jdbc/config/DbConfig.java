package co.istad.jdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DbConfig {

    private static Connection conn;

    public static Connection getConn() {
        return conn;
    }

    public static void init() {
        if (conn == null) {
            try {
                Class.forName("org.postgresql.Driver");

                // Make sure this matches your actual database name
                final String DB_URL = "jdbc:postgresql://localhost:5432/postgres";
                Properties properties = new Properties();
                properties.put("user", "postgres");
                properties.put("password", "12");

                conn = DriverManager.getConnection(DB_URL, properties);
                System.out.println("Database connected successfully!");
            } catch (ClassNotFoundException e) {
                System.out.println("Driver not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error connecting to database: " + e.getMessage());
            }
        }
    }
}