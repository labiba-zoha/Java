package Gui;

import javax.swing.*;

public class FirstGui {
    public static void main(String[] args) {
        JFrame myGUI=new JFrame();
        myGUI.setVisible(true);//shows the gui
        myGUI.setTitle("my first guli");//sets the tilte
        myGUI.setSize(800,600);//sets the gui size
        myGUI.setLocation(50,50);//sets the poision
        myGUI.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
