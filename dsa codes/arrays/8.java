import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class DrawLineApplet extends Applet {
    int x1, y1, x2, y2;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2: ");
        x1 = sc.nextInt();
        y1 = sc.nextInt();
        x2 = sc.nextInt();
        y2 = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawLine(x1, y1, x2, y2);
    }
}
