import java.awt.*;
public class Program15 {
    public static void main(String[] args) {
        Frame f = new Frame("List - Custom Layout");
        f.setLayout(null);
        List list = new List(4, false);
        list.add("Alpha"); list.add("Beta");
        list.setBounds(80,80,120,80);
        f.add(list);
        f.setSize(340,260);
        f.setVisible(true);
    }
}
