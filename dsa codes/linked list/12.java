import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Message Frame");
        f.setSize(300,120);
        JOptionPane.showMessageDialog(f,"This is a message in a new frame");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}