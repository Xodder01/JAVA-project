import java.sql.*;
public class Main {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
            Statement stmt = con.createStatement();
            stmt.executeUpdate("UPDATE students SET age=22 WHERE id=1");
            System.out.println("Record updated successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}