import java.text.*;
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        try {
            Date d = new SimpleDateFormat("yyyy-MM-dd").parse(s);
            System.out.println(d);
        } catch (Exception e) {
            System.out.println("Invalid Date");
        }
    }
}