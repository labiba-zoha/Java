package finalexam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class gui2 {
    ;
    public static void main(String[] args) {


        JFrame f = new JFrame("Convertor");
        f.setSize(100, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new GridLayout(2,2));

        JButton b1 = new JButton();
       b1.setBackground(Color.BLUE);
        f.add(b1);

        JButton b2= new JButton();
        b2.setBackground(Color.PINK);
        f.add(b2);
        JButton b3= new JButton();
        b3.setBackground(Color.RED);
        f.add(b3);
        JButton b4= new JButton();
        b4.setBackground(Color.MAGENTA);
        f.add(b4);

            b1.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    b1.setBackground(Color.PINK);
                    try {
                        Thread.sleep(50000);
                    }catch (InterruptedException e1)
                    {
                        System.out.println(e1.getMessage());
                    }
                    b2.setBackground(Color.BLUE);
                    try {
                        Thread.sleep(1000);
                    }catch (InterruptedException e1)
                    {
                        System.out.println(e1.getMessage());
                    }
                    b3.setBackground(Color.ORANGE);
                    try {
                        Thread.sleep(1000);
                    }catch (InterruptedException e1)
                    {
                        System.out.println(e1.getMessage());
                    }
                    b4.setBackground(Color.MAGENTA);
                    try {
                        Thread.sleep(1000);
                    }catch (InterruptedException e1)
                    {
                        System.out.println(e1.getMessage());
                    }
                    b1.setBackground(Color.GREEN);


                   //b1.setText(1+" ");
                    //b2.setText(2+" ");
                    //b3.setText(3+" ");
                    //b4.setText(4+" ");



                }
            });

            b4.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    b1.setText(1+" ");
                    b2.setText(3+" ");
                    b3.setText(2+" ");
                    b4.setText(4+" ");
                }
            });







        //t1.setBounds(70,50,12,14);

        f.setVisible(true);

    }
}
