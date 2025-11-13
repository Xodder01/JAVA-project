import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Close with WindowAdapter");
        f.setSize(300,120);
        f.addWindowListener(new java.awt.event.WindowAdapter(){ public void windowClosing(java.awt.event.WindowEvent e){ System.out.println("Window closing handled"); System.exit(0); }});
        f.setVisible(true);
    }
}