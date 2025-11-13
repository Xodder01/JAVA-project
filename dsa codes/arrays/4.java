import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class DrawPolygonApplet extends Applet {
    int n;
    int[] x, y;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of points: ");
        n = sc.nextInt();
        x = new int[n];
        y = new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter x"+i+" y"+i+": ");
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
    }
    public void paint(Graphics g) {
        g.drawPolygon(x, y, n);
    }
}
