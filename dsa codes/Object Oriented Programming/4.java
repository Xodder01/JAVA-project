import java.util.Scanner;
class P4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double area = Math.PI * r * r;
        double circumference = 2 * Math.PI * r;
        System.out.println("Area " + area);
        System.out.println("Circumference " + circumference);
        sc.close();
    }
}
