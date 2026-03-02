package Gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Myactionlisten implements ActionListener {
    JButton ok;
    JButton cancel;
     void addButtonRefernces(JButton yes,JButton no)
     {
         ok=yes;
         cancel=no;
     }
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("action performed");
        if(e.getSource()==ok)
        {
            System.out.println("u pressed ok");
        } else if (e.getSource()==cancel) {
            System.out.println("u pressed cancel");

        }
    }
}
