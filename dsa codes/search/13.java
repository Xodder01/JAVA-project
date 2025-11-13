import java.awt.*;
public class Program13 {
    public static void main(String[] args) {
        Frame f = new Frame("CheckboxGroup - Custom Layout");
        f.setLayout(null);
        CheckboxGroup g = new CheckboxGroup();
        Checkbox c1 = new Checkbox("Opt1", g, false);
        Checkbox c2 = new Checkbox("Opt2", g, true);
        c1.setBounds(80,80,80,30); c2.setBounds(170,80,80,30);
        f.add(c1); f.add(c2);
        f.setSize(340,220);
        f.setVisible(true);
    }
}
