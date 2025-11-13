import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class SmilingFaceApplet extends Applet {
    int x, y, size;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y size of face: ");
        x = sc.nextInt();
        y = sc.nextInt();
        size = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawOval(x, y, size, size); // face
        g.drawOval(x + size/5, y + size/5, size/5, size/5); // left eye
        g.drawOval(x + 3*size/5, y + size/5, size/5, size/5); // right eye
        g.drawArc(x + size/4, y + size/2, size/2, size/3, 180, 180); // smile
    }
}
