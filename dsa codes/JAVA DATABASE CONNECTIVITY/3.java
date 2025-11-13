import java.sql.*;
public class Main {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
            Statement stmt = con.createStatement();
            stmt.executeUpdate("INSERT INTO students VALUES (1, 'John', 20)");
            System.out.println("Record inserted successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}