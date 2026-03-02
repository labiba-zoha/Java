package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TextAreaAndscroll extends JFrame {
    private JButton clickButton;
    private JButton clincebutton;
    private   JLabel textLable;
    private JTextArea myarea;
    private JScrollPane mypane;


    public TextAreaAndscroll()
    {
        super("my GuiButton");
        setSize(500, 500);
        setLocation(800, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //creating flayout
        FlowLayout mylaout=new FlowLayout();
        Container c=getContentPane();
        c.setLayout(mylaout);


        textLable = new JLabel("are u sure about it");//crests a label
        add(textLable);//adding lable to the fram
        clickButton = new JButton("yes");

        add(clickButton);
        clickButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //System.out.println("u pressed ok");
                textLable.setText("u pressed yes button");

            }
        });

        clincebutton=new JButton("No");
        add(clincebutton);
        clincebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               // System.out.println("u pressed no");
                textLable.setText("OK");
            }
        });
        myarea=new JTextArea("  hi hi ");
        add(myarea);
        mypane=new JScrollPane(myarea);
       add(mypane);

        setVisible(true);

    }

    public static void main(String[] args) {
        new TextAreaAndscroll();

    }
}
