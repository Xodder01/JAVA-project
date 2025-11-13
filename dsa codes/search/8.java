import java.awt.*;
public class Program8 {
    public static void main(String[] args) {
        Frame f = new Frame("Label - FlowLayout");
        f.setLayout(new FlowLayout());
        Label l = new Label("This is a label");
        f.add(l);
        f.setSize(300,150);
        f.setVisible(true);
    }
}
