package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class myFrameasActionlistener extends JFrame implements ActionListener {
    private JButton clickButton;
    private JButton clincebutton;

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("action performed");
        if(e.getSource()==clickButton)
        {
            System.out.println("u pressed ok");
        } else if (e.getSource()==clincebutton) {
            System.out.println("u pressed cancel");

        }
    }

    public myFrameasActionlistener()
    {
        super("my GuiButton");
        setSize(500, 500);
        setLocation(800, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //creating flayout
        FlowLayout mylaout=new FlowLayout();
        Container c=getContentPane();
        c.setLayout(mylaout);


        JLabel textLable = new JLabel("are u sure about it");//crests a label
        add(textLable);//adding lable to the fram
         clickButton = new JButton("yes");
        add(clickButton);
        clickButton.addActionListener(this);
        clincebutton=new JButton("No");
        add(clincebutton);

        clincebutton.addActionListener(this);
        JLabel textable2=new JLabel("sure");
        add(textable2);


        setVisible(true);
    }

    public static void main(String[] args) {
        new myFrameasActionlistener();
    }

    }
