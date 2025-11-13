import java.io.*;
import java.util.*;
class PositiveNumberException extends Exception {
    PositiveNumberException(String msg) { super(msg); }
}
class Main {
    public static void main(String[] args) {
        try {
            int[] nums = {-1, -2, 3, -4};
            for (int n : nums) {
                if (n > 0) throw new PositiveNumberException("Positive number found: " + n);
            }
        } catch (PositiveNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}