import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Bordered Buttons");
        f.setSize(350,150);
        JButton b=new JButton("Push");
        b.setBorder(new LineBorder(Color.BLUE,3));
        f.setLayout(new FlowLayout());
        f.add(b);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}