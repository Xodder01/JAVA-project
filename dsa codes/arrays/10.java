import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class DrawArcApplet extends Applet {
    int x, y, width, height, startAngle, arcAngle;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y width height startAngle arcAngle: ");
        x = sc.nextInt();
        y = sc.nextInt();
        width = sc.nextInt();
        height = sc.nextInt();
        startAngle = sc.nextInt();
        arcAngle = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawArc(x, y, width, height, startAngle, arcAngle);
    }
}
