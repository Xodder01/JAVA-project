import java.awt.*;
public class Program12 {
    public static void main(String[] args) {
        Frame f = new Frame("CheckboxGroup - FlowLayout");
        f.setLayout(new FlowLayout());
        CheckboxGroup g = new CheckboxGroup();
        Checkbox c1 = new Checkbox("Male", g, false);
        Checkbox c2 = new Checkbox("Female", g, false);
        f.add(c1); f.add(c2);
        f.setSize(300,180);
        f.setVisible(true);
    }
}
