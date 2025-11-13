import java.sql.*;
import java.util.*;
class Main {
    public static void main(String[] args) {
        Date d = new Date();
        Timestamp t = new Timestamp(d.getTime());
        System.out.println(t);
    }
}