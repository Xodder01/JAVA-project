import java.util.Scanner;
import java.time.Year;
class P9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int salary = sc.nextInt();
        int hireYear = sc.nextInt();
        int years = Year.now().getValue() - hireYear;
        System.out.println(name + " years: " + years);
        sc.close();
    }
}
