import java.util.*;
class OddNumberException extends Exception {
    OddNumberException(String msg) { super(msg); }
}
class Main {
    static void checkEven(int n) throws OddNumberException {
        if (n % 2 != 0) throw new OddNumberException("Number is odd");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        try {
            checkEven(n);
            System.out.println("Number is even");
        } catch (OddNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}