import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Numeric Only Field");
        f.setSize(300,120);
        JTextField tf=new JTextField(15);
        tf.addKeyListener(new KeyAdapter(){ public void keyTyped(KeyEvent e){ char c=e.getKeyChar(); if(!Character.isDigit(c)) e.consume(); }});
        f.setLayout(new java.awt.FlowLayout());
        f.add(new JLabel("Enter numbers only:")); f.add(tf);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}