import java.util.*;
class Main {
    public static void main(String[] args) {
        String v = System.getProperty("java.version");
        if (v != null) {
            System.out.println("Java is installed");
        } else {
            System.out.println("Java is not installed");
        }
    }
}
