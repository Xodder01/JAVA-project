import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("TextArea and Password");
        f.setSize(400,250);
        JTextArea ta=new JTextArea(5,20);
        JPasswordField pf=new JPasswordField(20);
        f.setLayout(new FlowLayout());
        f.add(new JLabel("Enter text:"));
        f.add(ta);
        f.add(new JLabel("Password:"));
        f.add(pf);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}