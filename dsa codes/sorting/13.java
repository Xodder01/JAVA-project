class Base {
    void display() { System.out.println("Base"); }
}
class Derived extends Base {
    void display() { System.out.println("Derived"); }
}
public class Main13 {
    public static void main(String[] args) {
        Base b = new Derived();
        b.display();
    }
}
