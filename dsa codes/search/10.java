import java.awt.*;
public class Program10 {
    public static void main(String[] args) {
        Frame f = new Frame("Choice - FlowLayout");
        f.setLayout(new FlowLayout());
        Choice ch = new Choice();
        ch.add("Option 1");
        ch.add("Option 2");
        ch.add("Option 3");
        f.add(ch);
        f.setSize(300,180);
        f.setVisible(true);
    }
}
