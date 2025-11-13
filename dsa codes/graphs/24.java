import java.sql.*;
import java.util.*;
class Main {
    public static void main(String[] args) {
        Timestamp t = new Timestamp(System.currentTimeMillis());
        Date d = new Date(t.getTime());
        System.out.println(d);
    }
}