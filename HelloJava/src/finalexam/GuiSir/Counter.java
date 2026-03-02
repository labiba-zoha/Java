package finalexam.GuiSir;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Counter {
    public static void main(String[] args) {
        JFrame f = new JFrame("Swing Counter");
        f.setSize(400,200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());
        JTextField t1=new JTextField(10);
        t1.setText("0");
        JLabel l1=new JLabel("counter");
        JButton b1=new JButton("count");
        f.add(l1);
        f.add(t1);
        f.add(b1);
        b1.addActionListener(new ActionListener(){
            int count=1;
            @Override
            public void actionPerformed(ActionEvent e) {
                t1.setText(count+ " ");
                count++;

            }
        });




        f.setVisible(true);


    }
}
