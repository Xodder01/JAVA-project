abstract class AnimalB {
    abstract void eat();
    abstract void sleep();
}
class LionB extends AnimalB {
    void eat(){ System.out.println("Lion eats meat"); }
    void sleep(){ System.out.println("Lion sleeps in den"); }
}
class TigerB extends AnimalB {
    void eat(){ System.out.println("Tiger eats meat"); }
    void sleep(){ System.out.println("Tiger sleeps in forest"); }
}
class DeerB extends AnimalB {
    void eat(){ System.out.println("Deer eats grass"); }
    void sleep(){ System.out.println("Deer sleeps lightly"); }
}
public class Main18 {
    public static void main(String[] args) {
        new LionB().eat();
        new LionB().sleep();
        new TigerB().eat();
        new DeerB().eat();
    }
}
