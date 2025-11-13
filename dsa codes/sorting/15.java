abstract class AnimalA {
    abstract void sound();
}
class Lion extends AnimalA {
    void sound() { System.out.println("Roar"); }
}
class Tiger extends AnimalA {
    void sound() { System.out.println("Growl"); }
}
public class Main15 {
    public static void main(String[] args) {
        new Lion().sound();
        new Tiger().sound();
    }
}
