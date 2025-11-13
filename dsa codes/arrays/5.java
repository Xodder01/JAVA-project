import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class DrawRectangleApplet extends Applet {
    int x, y, width, height;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y width height: ");
        x = sc.nextInt();
        y = sc.nextInt();
        width = sc.nextInt();
        height = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawRect(x, y, width, height);
    }
}
