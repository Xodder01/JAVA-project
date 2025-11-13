import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Checkboxes and Radios");
        f.setSize(350,200);
        JCheckBox c1=new JCheckBox("C1"); JCheckBox c2=new JCheckBox("C2");
        JRadioButton r1=new JRadioButton("R1"); JRadioButton r2=new JRadioButton("R2");
        ButtonGroup g=new ButtonGroup(); g.add(r1); g.add(r2);
        f.setLayout(new FlowLayout());
        f.add(c1); f.add(c2); f.add(r1); f.add(r2);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}