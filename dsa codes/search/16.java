import java.awt.*;
public class Program16 {
    public static void main(String[] args) {
        Frame f = new Frame("TextArea - FlowLayout");
        f.setLayout(new FlowLayout());
        TextArea ta = new TextArea(5,20);
        f.add(ta);
        f.setSize(360,260);
        f.setVisible(true);
    }
}
