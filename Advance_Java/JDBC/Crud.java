package Advance_Java.JDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Crud {
    public void InsertStu() {
        try {
            Connection con = DB_connection.getConnection();

            String query = "INSERT INTO student(id, name) VALUES(?, ?)";

            PreparedStatement pt = con.prepareStatement(query);

            pt.setInt(1, 5);
            pt.setString(2, "sanket");

            pt.executeUpdate();
            
            System.out.println("Insert new student..");

            con.close();

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
