import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Font;
import java.util.Scanner;

public class SetFontApplet extends Applet {
    String msg;
    int size;
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        msg = sc.nextLine();
        System.out.print("Enter font size: ");
        size = sc.nextInt();
    }
    public void paint(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, size));
        g.drawString(msg, 50, 50);
    }
}
