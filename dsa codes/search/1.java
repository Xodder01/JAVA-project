import java.awt.*;
public class Program1 {
    public static void main(String[] args) {
        Frame f = new Frame("Button - FlowLayout");
        f.setLayout(new FlowLayout());
        Button b = new Button("Click Me");
        f.add(b);
        f.setSize(300,200);
        f.setVisible(true);
    }
}
