import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Mouse Event Demo");
        f.setSize(400,200);
        JLabel l=new JLabel("Click or move mouse here");
        l.addMouseListener(new MouseAdapter(){ public void mouseClicked(MouseEvent e){ l.setText("Clicked at "+e.getX()+","+e.getY()); }});
        l.addMouseMotionListener(new MouseMotionAdapter(){ public void mouseMoved(MouseEvent e){ /* no-op for smoothness */ }});
        f.setLayout(new java.awt.FlowLayout());
        f.add(l);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}