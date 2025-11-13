import java.util.Scanner;
class P12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String flight = sc.nextLine();
        String dest = sc.nextLine();
        String dep = sc.nextLine();
        int delay = sc.nextInt();
        dep = dep + "+" + delay + "min";
        System.out.println(flight + " to " + dest + " dep:" + dep + " delayed");
        sc.close();
    }
}
