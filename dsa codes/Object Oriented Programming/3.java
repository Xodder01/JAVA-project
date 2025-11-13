import java.util.Scanner;
class P3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        int h = sc.nextInt();
        int area = w * h;
        int perimeter = 2 * (w + h);
        System.out.println("Area " + area);
        System.out.println("Perimeter " + perimeter);
        sc.close();
    }
}
