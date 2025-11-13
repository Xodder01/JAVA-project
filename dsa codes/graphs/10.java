import java.text.*;
import java.util.*;
class Main {
    public static void main(String[] args) {
        Date d = new Date();
        String s = new SimpleDateFormat("yyyy-MM-dd").format(d);
        System.out.println(s);
    }
}