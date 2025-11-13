package pkg2;
public class A { public void showA() { System.out.println("Public Class A"); } }
public class B { public void showB() { System.out.println("Public Class B"); } }
public class C { public void showC() { System.out.println("Public Class C"); } }
public class D { public void showD() { System.out.println("Public Class D"); } }
class Main {
    public static void main(String[] args) {
        new A().showA();
        new B().showB();
        new C().showC();
        new D().showD();
    }
}
