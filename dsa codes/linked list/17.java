import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Applet-like Background Change");
        f.setSize(300,150);
        JButton b=new JButton("Change BG");
        b.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){ f.getContentPane().setBackground(Color.PINK); }});
        f.setLayout(new java.awt.FlowLayout());
        f.add(b);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}