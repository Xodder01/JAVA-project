import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Checkbox State");
        JCheckBox cb=new JCheckBox("Accept");
        JLabel out=new JLabel("State: Unchecked");
        cb.addItemListener(new ItemListener(){ public void itemStateChanged(ItemEvent e){ out.setText("State: "+(cb.isSelected()?"Checked":"Unchecked")+" Label: "+cb.getText()); }});
        f.setLayout(new java.awt.FlowLayout());
        f.add(cb); f.add(out);
        f.setSize(300,120);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}