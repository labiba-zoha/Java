package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.GridLayout;

public class panel extends JFrame {
    private JRadioButton b1;
    private JRadioButton b2;
    private JTextField l1;
    private JPanel pn1;
    private  JPanel pn2;
    private JLabel t1;
    private JLabel t2;
    private JLabel t3;
    public  panel()
    {
        super("mu panel");
        Container c=getContentPane();


       c.setLayout(new FlowLayout());//no layout
        pn1=new JPanel(new GridLayout(2,1));
       // pn1.setBounds(100,100,250,300);
        pn1.setBackground(Color.BLUE);
       // pn1.setSize(100,100);
        b1=new JRadioButton("x");

        b2=new JRadioButton("y");
        t1=new JLabel("x");
        t2=new JLabel("y");

        pn1.add(t1);
        pn1.add(b1);
        pn1.add(t2);
        pn1.add(b2);

        c.add(pn1);
        pn2=new JPanel(new FlowLayout());
        //pn2.setBounds(355,100,250,300);
        pn2.setBackground(Color.BLACK);

        add(pn2);





        setLocation(100,100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(200,200);
        setVisible(true);

    }

    public static void main(String[] args) {
        new panel();
    }
}
