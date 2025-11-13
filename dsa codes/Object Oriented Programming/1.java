import java.util.Scanner;
class P1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name1 = sc.nextLine();
        int age1 = sc.nextInt();
        sc.nextLine();
        String name2 = sc.nextLine();
        int age2 = sc.nextInt();
        System.out.println(name1 + " " + age1);
        System.out.println(name2 + " " + age2);
        sc.close();
    }
}
