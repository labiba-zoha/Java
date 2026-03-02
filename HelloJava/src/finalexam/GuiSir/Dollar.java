package finalexam.GuiSir;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dollar {
    public static void main(String[] args) {


        JFrame f = new JFrame("Swing Counter");
        f.setSize(400, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());
        JTextField t1 = new JTextField(10);
       // t1.setText("0");
        JLabel l1 = new JLabel("American dollar");
        JButton b1 = new JButton("Convert");
        JTextField t2 = new JTextField(25);
        JButton b2 = new JButton("clear all");
        f.add(l1);
        f.add(t1);
        f.add(t2);
        f.add(b1);
        f.add(b2);
        b1.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
               String s1=t1.getText();
               double dollar=Double.parseDouble(s1);
               double taka=dollar*100.0;
               t2.setText(taka+" ");

            }
        });
        b2.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
                t1.setText("0");
                t2.setText("0");

            }
        });




        f.setVisible(true);



    }
}
