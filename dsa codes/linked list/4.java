import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Radio Buttons");
        f.setSize(350,150);
        JRadioButton r1=new JRadioButton("Option A");
        JRadioButton r2=new JRadioButton("Option B");
        ButtonGroup g=new ButtonGroup();
        g.add(r1); g.add(r2);
        JLabel out=new JLabel("Selected: None");
        ActionListener al=new ActionListener(){ public void actionPerformed(ActionEvent e){ JRadioButton s=(JRadioButton)e.getSource(); out.setText("Selected: "+s.getText()); }};
        r1.addActionListener(al); r2.addActionListener(al);
        f.setLayout(new FlowLayout());
        f.add(r1); f.add(r2); f.add(out);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}