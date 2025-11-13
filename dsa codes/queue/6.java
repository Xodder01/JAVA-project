import java.util.*;
class DuplicateNumberException extends Exception {
    DuplicateNumberException(String msg) { super(msg); }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        try {
            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();
                if (!set.add(num)) throw new DuplicateNumberException("Duplicate number: " + num);
            }
            System.out.println("No duplicates found");
        } catch (DuplicateNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}