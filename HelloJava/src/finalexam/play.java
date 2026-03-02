package finalexam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class play {
    public static void main(String[] args) {



        JFrame f = new JFrame("Convertor");
        f.setSize(100, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());

        JButton b1 = new JButton();
        JLabel l1=new JLabel();
        f.add(l1);
        f.add(b1);


        b1.addActionListener(new ActionListener() {

            int count=3;



            public void actionPerformed(ActionEvent e) {
                int flag=0;


                   if(count>0)
                   {
                       l1.setText(count+" ........");
                       count--;
                   }
                   else if(count==0)
                       l1.setText("go,,,,");


            }
        });
        f.setVisible(true);
    }
}

