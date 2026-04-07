package admin;

import java.sql.Connection;
import java.sql.DriverManager;

public class db {
    public static Connection mycon() {
        Connection con = null;
        try {
            // Load SQLite Driver
            Class.forName("org.sqlite.JDBC"); 
            
            // Connect to your specific database file
            // Replace 'app_data.db' with the actual path to your file
            con = DriverManager.getConnection("jdbc:sqlite:app_data.db"); 
            
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }
        return con;
    }
}