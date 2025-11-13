import java.awt.*;
public class Program7 {
    public static void main(String[] args) {
        Frame f = new Frame("Checkbox - Custom Layout");
        f.setLayout(null);
        Checkbox cb = new Checkbox("I Agree");
        cb.setBounds(100,80,100,40);
        f.add(cb);
        f.setSize(320,200);
        f.setVisible(true);
    }
}
