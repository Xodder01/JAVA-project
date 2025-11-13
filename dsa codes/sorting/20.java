import java.util.Scanner;
abstract class Shape3D {
    abstract double calculateVolume();
    abstract double calculateSurfaceArea();
}
class Sphere extends Shape3D {
    double r; Sphere(double r){ this.r = r; }
    double calculateVolume(){ return (4.0/3.0) * Math.PI * r * r * r; }
    double calculateSurfaceArea(){ return 4 * Math.PI * r * r; }
}
class Cube extends Shape3D {
    double a; Cube(double a){ this.a = a; }
    double calculateVolume(){ return a * a * a; }
    double calculateSurfaceArea(){ return 6 * a * a; }
}
public class Main20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        Sphere s = new Sphere(r);
        System.out.println(s.calculateVolume());
        System.out.println(s.calculateSurfaceArea());
        double a = sc.nextDouble();
        Cube c = new Cube(a);
        System.out.println(c.calculateVolume());
        System.out.println(c.calculateSurfaceArea());
    }
}
