import java.awt.*;
public class Program6 {
    public static void main(String[] args) {
        Frame f = new Frame("Checkbox - FlowLayout");
        f.setLayout(new FlowLayout());
        Checkbox cb = new Checkbox("Accept");
        f.add(cb);
        f.setSize(300,150);
        f.setVisible(true);
    }
}
