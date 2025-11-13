import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Label Example");
        f.setSize(400,200);
        JLabel l=new JLabel("Hello, this is a label");
        l.setFont(new Font("SansSerif",Font.PLAIN,18));
        f.add(l);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}