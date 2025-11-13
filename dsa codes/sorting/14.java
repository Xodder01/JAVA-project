class AnimalD {
    void sound() { System.out.println("Some"); }
}
class Dog extends AnimalD {
    void sound() { System.out.println("Woof"); }
}
class CatD extends AnimalD {
    void sound() { System.out.println("Meow"); }
}
public class Main14 {
    public static void main(String[] args) {
        AnimalD a = new Dog();
        a.sound();
        a = new CatD();
        a.sound();
    }
}
