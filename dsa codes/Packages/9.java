package c4.sample;
public class Demo {
    protected int num=42;
    protected void show() {
        System.out.println("Protected number: "+num);
    }
}
class Main extends Demo {
    public static void main(String[] args) {
        Main m=new Main();
        m.show();
    }
}
