import java.awt.*;
import java.awt.event.*;
public class Program18 {
    public static void main(String[] args) {
        Frame f = new Frame("Calculator - GridLayout");
        f.setLayout(new GridLayout(5,4,5,5));
        TextField tf = new TextField();
        f.add(tf);
        for(int i=1;i<=9;i++) f.add(new Button(String.valueOf(i)));
        f.add(new Button("0"));
        f.add(new Button("+")); f.add(new Button("-"));
        f.add(new Button("*")); f.add(new Button("/"));
        f.add(new Button("="));
        f.setSize(320,420);
        f.setVisible(true);
    }
}
