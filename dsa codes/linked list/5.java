import javax.swing.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Key Event Demo");
        f.setSize(400,150);
        JTextField tf=new JTextField(20);
        JLabel l=new JLabel("Press keys in the text field");
        tf.addKeyListener(new KeyListener(){
            public void keyTyped(KeyEvent e){} 
            public void keyPressed(KeyEvent e){ l.setText("Key Pressed: "+KeyEvent.getKeyText(e.getKeyCode())); }
            public void keyReleased(KeyEvent e){} 
        });
        f.setLayout(new java.awt.FlowLayout());
        f.add(tf); f.add(l);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}