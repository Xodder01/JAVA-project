import java.util.Scanner;
class ShapeCircle {
    double getPerimeter() { return 0; }
    double getArea() { return 0; }
}
class Circle extends ShapeCircle {
    double r;
    Circle(double r) { this.r = r; }
    double getPerimeter() { return 2 * Math.PI * r; }
    double getArea() { return Math.PI * r * r; }
}
public class Main8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        Circle c = new Circle(r);
        System.out.println(c.getPerimeter());
        System.out.println(c.getArea());
    }
}
