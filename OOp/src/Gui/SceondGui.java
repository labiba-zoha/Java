package Gui;

import javax.swing.*;
import java.awt.*;

public class SceondGui extends JFrame {

    public SceondGui() {
        super("my secondGui");
        setVisible(true);
        setSize(500, 500);
        setLocation(800, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void paint(Graphics g)
    {
        super.paint(g);
        g.drawOval(100,100,50,50);
        g.create(100,40,30,20);
        g.drawRect(20,20,100,100);
    }

    public static void main(String[] args) {
        new SceondGui();
       // mygui.Paint();

    }
}
