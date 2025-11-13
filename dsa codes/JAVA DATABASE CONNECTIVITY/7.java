import java.sql.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            System.out.print("Enter row number: ");
            int row = sc.nextInt();
            if (rs.absolute(row)) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
            } else {
                System.out.println("Row not found!");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}