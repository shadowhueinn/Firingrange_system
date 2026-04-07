package admin;
import java.sql.*;
import java.io.File;
import javax.swing.JOptionPane;

public class Config {
    public static Connection configDB() {
        try {
            String projectPath = System.getProperty("user.dir");
            // Ensure the file name matches your SQLiteStudio name
            String url = "jdbc:sqlite:app_data.db";
            
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(url);
            
            Statement stmt = conn.createStatement();
            String createTable = "CREATE TABLE IF NOT EXISTS tbl_accounts ("
                    + "u_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "u_name TEXT NOT NULL,"
                    + "u_email TEXT NOT NULL UNIQUE,"
                    + "u_pass TEXT NOT NULL,"
                    + "u_type TEXT NOT NULL,"
                    + "u_status TEXT NOT NULL,"
                    + "u_image TEXT" // Matches your database structure
                    + ")";
            stmt.execute(createTable);
            return conn;
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e.getMessage());
            return null;
        }
    }
}