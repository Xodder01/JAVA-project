import java.sql.*;
public class Main {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
            Statement stmt = con.createStatement();
            stmt.executeUpdate("CREATE TABLE students (id INT PRIMARY KEY, name VARCHAR(50), age INT)");
            System.out.println("Table created successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}