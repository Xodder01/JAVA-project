import java.text.SimpleDateFormat;
import java.util.*;
class Main {
  public static void main(String[] args) {
    Date d = new Date();
    SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    System.out.println(f.format(d));
  }
}