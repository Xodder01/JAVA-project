import java.applet.Applet;
import java.awt.Color;
import java.util.Scanner;

public class BackgroundColorApplet extends Applet {
    public void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter RGB values (0-255): ");
        int r = sc.nextInt();
        int g = sc.nextInt();
        int b = sc.nextInt();
        setBackground(new Color(r, g, b));
    }
}
