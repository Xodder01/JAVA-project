import java.sql.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            System.out.println("1. Insert  2. Update  3. Delete");
            int ch = sc.nextInt();
            if (ch == 1) {
                rs.moveToInsertRow();
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                rs.updateInt(1, id);
                rs.updateString(2, name);
                rs.updateInt(3, age);
                rs.insertRow();
                System.out.println("Row inserted successfully!");
            } else if (ch == 2) {
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                while (rs.next()) {
                    if (rs.getInt(1) == id) {
                        System.out.print("Enter new Age: ");
                        int age = sc.nextInt();
                        rs.updateInt(3, age);
                        rs.updateRow();
                        System.out.println("Row updated successfully!");
                        break;
                    }
                }
            } else if (ch == 3) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                while (rs.next()) {
                    if (rs.getInt(1) == id) {
                        rs.deleteRow();
                        System.out.println("Row deleted successfully!");
                        break;
                    }
                }
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}