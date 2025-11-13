package pkg4;
public class Demo {
    public int data=100;
    public void show() {
        System.out.println("Public data: "+data);
    }
}
class Main {
    public static void main(String[] args) {
        Demo d=new Demo();
        d.show();
    }
}
