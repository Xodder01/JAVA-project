import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class DrawSquareApplet extends Applet {
    int x, y, side;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y side: ");
        x = sc.nextInt();
        y = sc.nextInt();
        side = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.drawRect(x, y, side, side);
    }
}
