import java.util.Scanner;
class P2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name1 = sc.nextLine();
        String breed1 = sc.nextLine();
        String name2 = sc.nextLine();
        String breed2 = sc.nextLine();
        name1 = sc.nextLine(); // modify via setter simulation
        breed2 = sc.nextLine();
        System.out.println(name1 + " " + breed1);
        System.out.println(name2 + " " + breed2);
        sc.close();
    }
}
