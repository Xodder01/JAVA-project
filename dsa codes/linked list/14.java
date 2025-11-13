import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Available Fonts");
        String[] fonts=java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        DefaultListModel<String> m=new DefaultListModel<>();
        for(String s:fonts) m.addElement(s);
        JList<String> list=new JList<>(m);
        f.add(new JScrollPane(list));
        f.setSize(400,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}