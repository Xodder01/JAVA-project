import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class RoundedRectangleApplet extends Applet {
    int x, y, width, height, arcWidth, arcHeight;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y width height arcWidth arcHeight: ");
        x = sc.nextInt();
        y = sc.nextInt();
        width = sc.nextInt();
        height = sc.nextInt();
        arcWidth = sc.nextInt();
        arcHeight = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
}
