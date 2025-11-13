import java.util.Scanner;
class P6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String job = sc.nextLine();
        double salary = sc.nextDouble();
        double raise = sc.nextDouble();
        salary += raise;
        System.out.println(name + " " + job + " " + salary);
        sc.close();
    }
}
