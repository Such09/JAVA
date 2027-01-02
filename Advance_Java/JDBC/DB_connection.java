package Advance_Java.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB_connection {
    public static Connection getConnection() {
        Connection con = null;

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            String url = "jdbc:mysql://gateway01.ap-southeast-1.prod.aws.tidbcloud.com:4000/test?sslMode=VERIFY_IDENTITY";
            String username = "3WD7mujkWNSsEgG.root";
            String password = "caw8ZLC22BNX38zI";

            // Connect to DataBase
            con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}