package Gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class swingdesing extends JFrame {
    private JPanel panelnain;
    private JLabel label1;
    private JTextField textField1;
    private JTextField textField2;
    private JButton cToFButton;
    private JButton fToCButton;

    public swingdesing() {

        cToFButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String celsr=textField1.getText();//to get the string from textfield
                double cel=Double.parseDouble(celsr);
                double res=(cel*(9.0/5))+32;
                String fers=res+" ";
                textField2.setText(fers);//to set the result in gui




            }
        });

    }

    public static void main(String[] args) {
       swingdesing mylife=new swingdesing();
       mylife.setVisible(true);
       mylife.setContentPane(mylife.panelnain);
       mylife.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    }
}
