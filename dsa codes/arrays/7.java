import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class ConcentricCirclesApplet extends Applet {
    int x, y, radiusStep;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x y radiusStep: ");
        x = sc.nextInt();
        y = sc.nextInt();
        radiusStep = sc.nextInt();
    }
    public void paint(Graphics g) {
        for(int i=1;i<=4;i++){
            g.drawOval(x, y, i*radiusStep, i*radiusStep);
        }
    }
}
