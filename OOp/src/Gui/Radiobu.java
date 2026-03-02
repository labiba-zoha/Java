package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

public class Radiobu extends JFrame {
    private JRadioButton b1;
    private JRadioButton b2;
    private JTextArea l1;
    private JTextField l2;

    public Radiobu() {
        super("my gui");
        Container c = getContentPane();
        c.setLayout(null);//no layout
        b1 = new JRadioButton("male");
        b1.setBounds(50, 50, 20, 10);
        c.add(b1);
        b2 = new JRadioButton("female");
        b2.setText("female");
        b2.setBounds(50, 100, 20, 10);
        c.add(b2);
        l1 = new JTextArea();
        l1.setBounds(100, 100, 140, 150);
        c.add(l1);
        Handlers h1=new Handlers() ;
        b1.addActionListener(h1);
        b2.addActionListener(h1);





        setSize(200, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }
    class Handlers implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()==b1)
            {
                l1.setText("u selceted maale");
            }
            else {
                l1.setText("u selcerd female");
            }
        }
    }


    public static void main(String[] args) {
        new Radiobu();
    }
}
