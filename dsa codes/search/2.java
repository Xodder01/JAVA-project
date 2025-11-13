import java.awt.*;
public class Program2 {
    public static void main(String[] args) {
        Frame f = new Frame("Button - Custom Layout");
        f.setLayout(null);
        Button b = new Button("Custom Button");
        b.setBounds(90,80,120,40);
        f.add(b);
        f.setSize(320,240);
        f.setVisible(true);
    }
}
