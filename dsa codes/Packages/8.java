package pkg3;
public class Demo {
    protected int val=10;
    protected void display() {
        System.out.println("Protected value: "+val);
    }
}
class Main extends Demo {
    public static void main(String[] args) {
        Main obj=new Main();
        obj.display();
    }
}
