import java.awt.*;
public class Program11 {
    public static void main(String[] args) {
        Frame f = new Frame("Choice - Custom Layout");
        f.setLayout(null);
        Choice ch = new Choice();
        ch.add("A"); ch.add("B");
        ch.setBounds(80,80,120,30);
        f.add(ch);
        f.setSize(320,220);
        f.setVisible(true);
    }
}
