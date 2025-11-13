import javax.swing.*;
import java.awt.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("Continuous Dots");
        f.setSize(400,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        while(true){
            Graphics g=f.getGraphics();
            for(int i=0;i<50;i++) g.fillOval((int)(Math.random()*350),(int)(Math.random()*250),3,3);
            try{ Thread.sleep(200); }catch(Exception ex){ break; }
        }
    }
}