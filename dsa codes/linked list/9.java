import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f1=new JFrame("Frame 1");
        JFrame f2=new JFrame("Frame 2");
        f1.setSize(300,150); f2.setSize(300,150);
        JButton b=new JButton("Open Frame 2");
        b.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){ f2.setVisible(true); }});
        f1.setLayout(new java.awt.FlowLayout());
        f1.add(b);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setVisible(true);
    }
}