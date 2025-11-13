import java.util.Scanner;
class P24 {
    static double area(double r) { return Math.PI*r*r; }
    static int area(int w,int h) { return w*h; }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        int w = sc.nextInt();
        int h = sc.nextInt();
        System.out.println(area(r));
        System.out.println(area(w,h));
        sc.close();
    }
}
