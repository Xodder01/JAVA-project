import java.sql.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");

            PreparedStatement insertStmt = con.prepareStatement("INSERT INTO students VALUES (?, ?, ?)");
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            System.out.print("Enter Name: ");
            String name = sc.next();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            insertStmt.setInt(1, id);
            insertStmt.setString(2, name);
            insertStmt.setInt(3, age);
            insertStmt.executeUpdate();
            System.out.println("Data inserted successfully using PreparedStatement!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}