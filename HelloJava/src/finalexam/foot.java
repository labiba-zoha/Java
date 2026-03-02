package finalexam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class foot {
    public static void main(String[] args) {
        JFrame f = new JFrame("Convertor");
        f.setSize(100, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f.setLayout(new FlowLayout());
        JLabel l1 = new JLabel("Foot");

        //l1.setBounds(50,50,14,15);
        f.add(l1);
        JTextField t1 = new JTextField(15);
        f.add(t1);

        //t1.setBounds(70,50,12,14);
        JButton b1 = new JButton("convert to inch");
        b1.setSize(15, 10);
        f.add(b1);

        JLabel l2 = new JLabel("inch");
        f.add(l2);
        JButton b2 = new JButton("covert to foot");
        f.add(b2);


        JTextField t2 = new JTextField(15);
        f.add(t2);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = t1.getText();
                int foot = Integer.parseInt(str);
                int inch = foot * 12;
                String stf = inch + " ";
                t2.setText(stf);


            }
        });

        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = t2.getText();
                int inch=Integer.parseInt(str);
                int foot=inch/12;
                 String stf=foot+" ";
                t1.setText(stf);

            }
        });


        f.setVisible(true);

    }
}

