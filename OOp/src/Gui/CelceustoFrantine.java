package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CelceustoFrantine {

    public static void main(String[] args) {
        JFrame frame=new JFrame("my covertor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300,200);
        frame.setLocation(50,50);
        FlowLayout mylifes=new FlowLayout();
        frame.setLayout(mylifes);
        JLabel text1=new JLabel("enter the celcus");
        frame.add(text1);
        JTextField celcus=new JTextField(20);



        //celcus.setColumns(20);
        frame.add(celcus);
        JButton mybuttin=new JButton("covet");
        frame.add(mybuttin);
        JLabel output=new JLabel("output");

        frame.add(output);
        //output.
       JTextField fartext=new JTextField(20);
        frame.add(fartext);
        mybuttin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String celsr=celcus.getText();//to get the string from textfield
                double cel=Double.parseDouble(celsr);
                double res=(cel*(9.0/5))+32;
                String fers=res+" ";
                fartext.setText(fers);//to set the result in gui




            }
        });


        frame.setVisible(true);
    }
}
