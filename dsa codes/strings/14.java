import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        int a = Integer.parseInt(n);
        int b = Integer.parseInt(n + n);
        int c = Integer.parseInt(n + n + n);
        System.out.println(a + b + c);
    }
}
