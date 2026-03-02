import javax.swing.*;
import java.awt.*;

public class Painter extends JPanel {
     public DrawableShape[] array=new DrawableShape[100];
    public int size=0;
    JPanel panel=new JPanel();
    public Painter()
    {

    }
    public void addshape(DrawableShape s)
    {
        array[size]=s;
        size++;
    }

    public void paint(Graphics g)
    {
        //g.drawRect(50 ,50 ,100 ,100);
        for(DrawableShape s:array)
        {
            s.paintMe(g);
        }
    }

    public static void main(String[] args) {
        Painter p=new Painter();
        //Drawablecir

        JFrame myfram=new JFrame();
        myfram.setSize(800,800);
        myfram.setContentPane(p);
        myfram.setVisible(true);
    }


        }


