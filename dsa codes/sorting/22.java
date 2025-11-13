abstract class PersonA2 {
    abstract void eat();
    abstract void exercise();
}
class Athlete extends PersonA2 {
    void eat(){ System.out.println("Athlete eats protein"); }
    void exercise(){ System.out.println("Athlete trains daily"); }
}
class LazyPerson extends PersonA2 {
    void eat(){ System.out.println("Lazy eats junk"); }
    void exercise(){ System.out.println("Lazy avoids exercise"); }
}
public class Main22 {
    public static void main(String[] args) {
        new Athlete().eat();
        new Athlete().exercise();
        new LazyPerson().eat();
    }
}
