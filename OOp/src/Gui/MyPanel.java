package Gui;




import javax.swing.*;
import java.awt.*;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyPanel extends JFrame {
        private JRadioButton b1;
        private JRadioButton b2;
        private JTextField l1;
        private JPanel pn1;
        private JPanel pn2;
        private JLabel t1;
        private JLabel t2;
        private JLabel t3;

        public MyPanel() {
            super("My Panel");
            Container c = getContentPane();
            c.setLayout(new BorderLayout());// no layout

            pn1 = new JPanel(new GridLayout(2, 1));
            //pn1.setBounds(100, 100, 250, 300);
           // pn1.setBackground(Color.BLUE);

            ButtonGroup buttonGroup = new ButtonGroup();
            b1 = new JRadioButton("x");
            b2 = new JRadioButton("y");

            t1 = new JLabel("x");
            t2 = new JLabel("y");
            b1.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                   // int x=Integer.parseInt(l1)
                    //System.out.println("hi");
                    l1.setText("hi");
                }
            });
            b2.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                   // System.out.println("bye");
                    l1.setText("bye");
                }
            });

            pn1.add(t1);

            pn1.add(b1);
            pn1.add(t2);
            pn1.add(b2);

            buttonGroup.add(b1);
            buttonGroup.add(b2);

            c.add(pn1,BorderLayout.WEST);

            pn2 = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Set FlowLayout with left alignment
            pn2.setBounds(355, 100, 250, 300);

           // pn2.setBackground(Color.BLACK);
            t3=new JLabel("ouput");
            l1=new JTextField(15);
            pn2.add(t3);
            pn2.add(l1);
            //c.add(pn2);

            c.add(pn2,BorderLayout.EAST);

            setLocation(100, 100);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(700, 400);
            // Adjusted the size to make both panels the same
                  setVisible(true);
        }

        public static void main(String[] args) {
            new MyPanel();
        }
    }
