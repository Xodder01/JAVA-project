package pkg1;
class A { void showA() { System.out.println("Class A"); } }
class B { void showB() { System.out.println("Class B"); } }
class C { void showC() { System.out.println("Class C"); } }
public class Main {
    public static void main(String[] args) {
        new A().showA();
        new B().showB();
        new C().showC();
    }
}
