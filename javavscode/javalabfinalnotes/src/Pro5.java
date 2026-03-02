import javax.swing.*;
import java.awt.*;

public class Pro5 {
    public static void main(String[] args) {
        double a,b,c,r1,r2;
        a=Double.parseDouble(JOptionPane.showInputDialog(null,"enter a","the first dialouge box",JOptionPane.QUESTION_MESSAGE));

        b=Double.parseDouble(JOptionPane.showInputDialog(null,"enter b","the second dialouge box",JOptionPane.QUESTION_MESSAGE));
        c=Double.parseDouble(JOptionPane.showInputDialog(null,"enter c","the third dialouge box",JOptionPane.QUESTION_MESSAGE));
    double D;
    D=b*b-4*a*c;
    if(D>0)
    {
        r1=(-b+Math.sqrt(D))/(2*a);
        r2=(-b-Math.sqrt(D))/(2*a);
        JOptionPane.showMessageDialog(null,"the root are"+r1);
        JOptionPane.showMessageDialog(null,"the root are"+r2);

    }
    else if(D==0)
    {
        r1=r2=(-b)/(2*a);
        JOptionPane.showMessageDialog(null,"the root r1=r2="+r1);
    }
    else
    {
        JOptionPane.showMessageDialog(null,"this equaton ha s no roots");
    }


    }
}
