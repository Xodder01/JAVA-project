import java.util.Scanner;
abstract class ShapeA {
    abstract double calculateArea();
    abstract double calculatePerimeter();
}
class CircleA extends ShapeA {
    double r;
    CircleA(double r) { this.r = r; }
    double calculateArea() { return Math.PI * r * r; }
    double calculatePerimeter() { return 2 * Math.PI * r; }
}
class TriangleA extends ShapeA {
    double a,b,c,base,height;
    TriangleA(double a,double b,double c,double base,double height){ this.a=a; this.b=b; this.c=c; this.base=base; this.height=height; }
    double calculateArea(){ return 0.5 * base * height; }
    double calculatePerimeter(){ return a + b + c; }
}
public class Main16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        CircleA c = new CircleA(r);
        System.out.println(c.calculateArea());
        System.out.println(c.calculatePerimeter());
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c1 = sc.nextDouble();
        double base = sc.nextDouble();
        double height = sc.nextDouble();
        TriangleA t = new TriangleA(a,b,c1,base,height);
        System.out.println(t.calculateArea());
        System.out.println(t.calculatePerimeter());
    }
}
