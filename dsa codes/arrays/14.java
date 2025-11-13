import java.applet.Applet;
import java.awt.Graphics;
import java.util.Date;

public class DigitalClockApplet extends Applet implements Runnable {
    Thread t;
    public void init() {
        t = new Thread(this);
        t.start();
    }
    public void run() {
        while(true) {
            repaint();
            try { Thread.sleep(1000); } catch(Exception e) {}
        }
    }
    public void paint(Graphics g) {
        g.drawString(new Date().toString(), 50, 50);
    }
}
