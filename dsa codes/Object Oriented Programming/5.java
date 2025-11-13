import java.util.Scanner;
import java.util.ArrayList;
class P5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> titles = new ArrayList<String>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            titles.add(sc.nextLine());
        }
        int removeIndex = sc.nextInt();
        sc.nextLine();
        if (removeIndex >= 0 && removeIndex < titles.size()) {
            titles.remove(removeIndex);
        }
        for (String t : titles) {
            System.out.println(t);
        }
        sc.close();
    }
}
