import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;
class P18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Double> menu = new HashMap<String, Double>();
        menu.put(sc.nextLine(), sc.nextDouble());
        sc.nextLine();
        int r1 = sc.nextInt();
        double sum=0;
        for(int i=0;i<r1;i++) sum+=sc.nextInt();
        System.out.println(sum / (double) r1);
        sc.close();
    }
}
