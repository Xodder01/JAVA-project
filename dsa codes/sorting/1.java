class Animal {
    void makeSound() {
        System.out.println("Some sound");
    }
}
class Cat extends Animal {
    void makeSound() {
        System.out.println("Bark");
    }
}
public class Main1 {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.makeSound();
    }
}
