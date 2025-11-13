import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Email Validation");
        f.setSize(400,150);
        JTextField tf=new JTextField(20);
        JButton b=new JButton("Validate");
        JLabel out=new JLabel("Enter email and click Validate");
        b.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){
            String s=tf.getText();
            boolean ok=s.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"); out.setText(ok?"Valid Email":"Invalid Email"); }});
        f.setLayout(new java.awt.FlowLayout());
        f.add(new JLabel("Email:")); f.add(tf); f.add(b); f.add(out);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}