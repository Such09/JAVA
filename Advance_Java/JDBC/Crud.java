package Advance_Java.JDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Crud {

    //  Insert new student in DataBase
    public void InsertStu() {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter id: ");
        int id = sc.nextInt();

        IO.print("Enter name: ");
        String name = sc.next();

        try {
            Connection con = DB_connection.getConnection();

            String query = "INSERT INTO student(id, name) VALUES(?, ?)";

            PreparedStatement pt = con.prepareStatement(query);

            pt.setInt(1, id);
            pt.setString(2, name);

            pt.executeUpdate();
            
            System.out.println("Insert new student..");

            con.close();

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }finally{
            sc.close();
        }
    }

    //  Read student with id
    void ReadStu() {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter id: ");
        int id = sc.nextInt();

        try {
            Connection con = DB_connection.getConnection();

            String query = "SELECT * FROM student WHERE id = " + id;

            PreparedStatement pt = con.prepareStatement(query);

            ResultSet result = pt.executeQuery();

            result.next();

            IO.println(result.getInt(1) + "  " + result.getString(2));
            
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            sc.close();
        }
    }

}
