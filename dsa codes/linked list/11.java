import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Main {
    public static void main(String[] args) {
        JFrame f=new JFrame("List Selection");
        f.setSize(350,200);
        DefaultListModel<String> m=new DefaultListModel<>();
        m.addElement("One"); m.addElement("Two"); m.addElement("Three");
        JList<String> list=new JList<>(m);
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JButton b=new JButton("Show Selected");
        JLabel out=new JLabel("Selected: None");
        b.addActionListener(new ActionListener(){ public void actionPerformed(ActionEvent e){ out.setText("Selected: "+list.getSelectedValuesList()); }});
        f.setLayout(new FlowLayout());
        f.add(new JScrollPane(list)); f.add(b); f.add(out);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}