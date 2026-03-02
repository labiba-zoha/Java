package Gui;

import javax.swing.*;
import java.awt.*;

public class Guibutton  extends JFrame {
    public Guibutton() {
        super("my GuiButton");
        setSize(500, 500);
        setLocation(800, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //creating flayout
        FlowLayout mylaout=new FlowLayout();
        Container c=getContentPane();
        c.setLayout(mylaout);
         Myactionlisten mylife=new Myactionlisten();

        JLabel textLable = new JLabel("are u sure about it");//crests a label
        add(textLable);//adding lable to the fram
        JButton clickButton = new JButton("yes");
        add(clickButton);
        clickButton.addActionListener(mylife);
        JButton clincebutton=new JButton("No");
        add(clincebutton);
        mylife.addButtonRefernces(clickButton,clincebutton);
        clincebutton.addActionListener(mylife);
        JLabel textable2=new JLabel("sure");
        add(textable2);


        setVisible(true);

    }
}
    class guimain{

    public static void main(String[] args) {
        new Guibutton();
    }
}
