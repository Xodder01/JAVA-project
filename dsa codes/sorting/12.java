class A {
    void show() { System.out.println("A show"); }
}
class B extends A {
    void show() {
        super.show();
        System.out.println("B show");
    }
}
public class Main12 {
    public static void main(String[] args) {
        new B().show();
    }
}
