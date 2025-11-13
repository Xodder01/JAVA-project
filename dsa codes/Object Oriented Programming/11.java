import java.util.Scanner;
import java.util.ArrayList;
class P11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<String>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            books.add(sc.nextLine());
        }
        String rem = sc.nextLine();
        books.remove(rem);
        for (String b : books) {
            System.out.println(b);
        }
        sc.close();
    }
}
