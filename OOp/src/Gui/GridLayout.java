package Gui;

import javax.swing.*;
import java.awt.*;

public class GridLayout extends JFrame {
    public GridLayout() {
        setTitle("mu fram");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        BorderLayout mylayout = new BorderLayout();
        add(new JButton("north"),mylayout);
        add(new JButton("south"));
        add(new JButton("west"));
        add(new JButton("east"));
        setLayout(mylayout);
        setVisible(true);

    }


    public static void main(String[] args) {
        new GridLayout();
    }
}
