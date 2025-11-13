class Shape {
    double getArea() {
        return 0;
    }
}
class Rectangle extends Shape {
    double width;
    double height;
    Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }
    double getArea() {
        return width * height;
    }
}
import java.util.Scanner;
public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double w = sc.nextDouble();
        double h = sc.nextDouble();
        Rectangle r = new Rectangle(w, h);
        System.out.println(r.getArea());
    }
}
