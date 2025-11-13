class AnimalMove {
    void move() {
        System.out.println("Move");
    }
}
class Cheetah extends AnimalMove {
    void move() {
        System.out.println("Run");
    }
}
public class Main6 {
    public static void main(String[] args) {
        Cheetah c = new Cheetah();
        c.move();
    }
}
