import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int[] b = a.clone();
        if (n > 1) {
            int t = b[0];
            b[0] = b[n - 1];
            b[n - 1] = t;
        }
        for (int x : b) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
