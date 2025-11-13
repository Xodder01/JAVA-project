import java.awt.*;
public class Program17 {
    public static void main(String[] args) {
        Frame f = new Frame("TextArea - Custom Layout");
        f.setLayout(null);
        TextArea ta = new TextArea();
        ta.setBounds(60,60,240,140);
        f.add(ta);
        f.setSize(380,320);
        f.setVisible(true);
    }
}
