package finalexam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class swap {
    public static void main(String[] args) {


        JFrame f = new JFrame("Convertor");
        f.setSize(100, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());
        JTextField f1=new JTextField(5);
        JTextField f2=new JTextField(5);


        JButton b1 = new JButton();
        //b1.setBackground(Color.BLUE);
        f.add(f1);
        f.add(f2);
        f.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s1=f1.getText();
                String s2=f2.getText();
                f1.setText(s2);
                f2.setText(s1);

            }
        });
        f.setVisible(true);

    }
}
