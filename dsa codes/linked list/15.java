import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Text in Fonts");
        f.setSize(400,200);
        JLabel l1=new JLabel("Serif Font"); l1.setFont(new Font("Serif",Font.PLAIN,18));
        JLabel l2=new JLabel("Monospaced Font"); l2.setFont(new Font("Monospaced",Font.PLAIN,18));
        f.setLayout(new FlowLayout());
        f.add(l1); f.add(l2);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}