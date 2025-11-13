import java.applet.Applet;
import java.awt.Graphics;
import java.util.Scanner;

public class HelloWorldViewerApplet extends Applet {
    String msg;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message for viewer: ");
        msg = sc.nextLine();
    }
    public void paint(Graphics g) {
        g.drawString(msg, 50, 50);
    }
}
