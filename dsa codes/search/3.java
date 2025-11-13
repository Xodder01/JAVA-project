import java.awt.*;
public class Program3 {
    public static void main(String[] args) {
        Frame f = new Frame("BorderLayout Buttons");
        f.setLayout(new BorderLayout());
        f.add(new Button("North"), BorderLayout.NORTH);
        f.add(new Button("South"), BorderLayout.SOUTH);
        f.add(new Button("East"), BorderLayout.EAST);
        f.add(new Button("West"), BorderLayout.WEST);
        f.add(new Button("Center"), BorderLayout.CENTER);
        f.setSize(450,320);
        f.setVisible(true);
    }
}
