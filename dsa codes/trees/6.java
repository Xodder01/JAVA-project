interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Drawable {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

class Triangle implements Drawable {
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}

public class Main6 {
    public static void main(String[] args) {
        Drawable c = new Circle();
        Drawable r = new Rectangle();
        Drawable t = new Triangle();
        c.draw();
        r.draw();
        t.draw();
    }
}
