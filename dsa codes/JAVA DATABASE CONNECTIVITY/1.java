import java.sql.*;
public class Main {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
            System.out.println("Connection established successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}