abstract class Bird {
    abstract void fly();
    abstract void makeSound();
}
class Eagle extends Bird {
    void fly(){ System.out.println("Eagle soars high"); }
    void makeSound(){ System.out.println("Eagle screeches"); }
}
class Hawk extends Bird {
    void fly(){ System.out.println("Hawk glides"); }
    void makeSound(){ System.out.println("Hawk cries"); }
}
public class Main25 {
    public static void main(String[] args) {
        new Eagle().fly();
        new Eagle().makeSound();
        new Hawk().fly();
    }
}
