import java.util.Scanner;
abstract class GeometricShape {
    abstract double area();
    abstract double perimeter();
}
class TriangleG extends GeometricShape {
    double a,b,c;
    TriangleG(double a,double b,double c){ this.a=a; this.b=b; this.c=c; }
    double area(){ double s=(a+b+c)/2; return Math.sqrt(s*(s-a)*(s-b)*(s-c)); }
    double perimeter(){ return a+b+c; }
}
class SquareG extends GeometricShape {
    double side; SquareG(double s){ this.side = s; }
    double area(){ return side*side; }
    double perimeter(){ return 4*side; }
}
public class Main26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        TriangleG t = new TriangleG(a,b,c);
        System.out.println(t.area());
        System.out.println(t.perimeter());
        double s = sc.nextDouble();
        SquareG sq = new SquareG(s);
        System.out.println(sq.area());
        System.out.println(sq.perimeter());
    }
}
