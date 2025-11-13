import java.awt.*;
public class Program5 {
    public static void main(String[] args) {
        Frame f = new Frame("TextField - Custom Layout");
        f.setLayout(null);
        TextField tf = new TextField();
        tf.setBounds(60,80,200,30);
        f.add(tf);
        f.setSize(340,220);
        f.setVisible(true);
    }
}
