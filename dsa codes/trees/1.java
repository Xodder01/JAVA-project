interface Shape {
    double getArea();
}

class Rectangle implements Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l;
        width = w;
    }
    public double getArea() {
        return length * width;
    }
}

class Circle implements Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle implements Shape {
    double base, height;
    Triangle(double b, double h) {
        base = b;
        height = h;
    }
    public double getArea() {
        return 0.5 * base * height;
    }
}

public class Main1 {
    public static void main(String[] args) {
        Shape r = new Rectangle(10, 5);
        Shape c = new Circle(7);
        Shape t = new Triangle(8, 6);

        System.out.println("Rectangle Area: " + r.getArea());
        System.out.println("Circle Area: " + c.getArea());
        System.out.println("Triangle Area: " + t.getArea());
    }
}
