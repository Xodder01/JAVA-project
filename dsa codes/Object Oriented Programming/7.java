import java.util.Scanner;
import java.util.ArrayList;
class Account7 {
    String id;
    double bal;
    Account7(String id, double bal) {
        this.id = id;
        this.bal = bal;
    }
}
class P7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account7> list = new ArrayList<Account7>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String id = sc.next();
            double bal = sc.nextDouble();
            list.add(new Account7(id, bal));
        }
        String op = sc.next();
        String target = sc.next();
        double amt = sc.nextDouble();
        for (Account7 a : list) {
            if (a.id.equals(target)) {
                if (op.equals("deposit")) {
                    a.bal += amt;
                } else if (op.equals("withdraw")) {
                    a.bal -= amt;
                }
                System.out.println(a.id + " " + a.bal);
            }
        }
        sc.close();
    }
}
