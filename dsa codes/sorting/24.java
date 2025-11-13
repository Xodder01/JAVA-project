abstract class Shape2D {
    abstract void draw();
    abstract void resize(double factor);
}
class Rectangle2D extends Shape2D {
    void draw(){ System.out.println("Rectangle drawn"); }
    void resize(double f){ System.out.println("Rectangle resized by " + f); }
}
class Circle2D extends Shape2D {
    void draw(){ System.out.println("Circle drawn"); }
    void resize(double f){ System.out.println("Circle resized by " + f); }
}
public class Main24 {
    public static void main(String[] args) {
        Rectangle2D r = new Rectangle2D();
        r.draw();
        r.resize(2.0);
        Circle2D c = new Circle2D();
        c.draw();
    }
}
