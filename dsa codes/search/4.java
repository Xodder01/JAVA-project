import java.awt.*;
public class Program4 {
    public static void main(String[] args) {
        Frame f = new Frame("TextField - FlowLayout");
        f.setLayout(new FlowLayout());
        TextField tf = new TextField(20);
        f.add(tf);
        f.setSize(320,150);
        f.setVisible(true);
    }
}
