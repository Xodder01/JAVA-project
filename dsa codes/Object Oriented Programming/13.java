import java.util.Scanner;
import java.util.ArrayList;
class Product {
    String name;
    int qty;
    Product(String n, int q) { name = n; qty = q; }
}
class P13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<Product>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String nm = sc.next();
            int q = sc.nextInt();
            list.add(new Product(nm, q));
        }
        for (Product p : list) {
            if (p.qty < 5) {
                System.out.println(p.name + " low");
            }
        }
        sc.close();
    }
}
