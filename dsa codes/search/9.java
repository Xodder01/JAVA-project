import java.awt.*;
public class Program9 {
    public static void main(String[] args) {
        Frame f = new Frame("Label - Custom Layout");
        f.setLayout(null);
        Label l = new Label("Custom Label");
        l.setBounds(100,80,120,40);
        f.add(l);
        f.setSize(320,200);
        f.setVisible(true);
    }
}
