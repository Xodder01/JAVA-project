import java.awt.*;
public class Program14 {
    public static void main(String[] args) {
        Frame f = new Frame("List - FlowLayout");
        f.setLayout(new FlowLayout());
        List list = new List(4, true);
        list.add("One"); list.add("Two"); list.add("Three");
        f.add(list);
        f.setSize(320,220);
        f.setVisible(true);
    }
}
