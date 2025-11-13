import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class DrawCircleApplet extends Applet {
    int x, y, radius;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y radius: ");
        x = sc.nextInt();
        y = sc.nextInt();
        radius = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawOval(x, y, radius*2, radius*2);
    }
}
