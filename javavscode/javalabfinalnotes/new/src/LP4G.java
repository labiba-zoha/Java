import javax.swing.*;

public class LP4G {
    public static void main(String[] args) {
        double a, b, c, d, e, f, x;
        //a = Double.parseDouble(JOptionPane.showInputDialog(null, " enter first number", "input first inger", JOptionPane.QUESTION_MESSAGE));
        //b = Double.parseDouble(JOptionPane.showInputDialog(null, " enter second number", "input second inger", JOptionPane.QUESTION_MESSAGE));
       // c = Double.parseDouble(JOptionPane.showInputDialog(null, " enter third number", "input first inger", JOptionPane.QUESTION_MESSAGE));
       // d = Double.parseDouble(JOptionPane.showInputDialog(null, " enter fortu number", "input first inger", JOptionPane.QUESTION_MESSAGE));
        //e = Double.parseDouble(JOptionPane.showInputDialog(null, " enter fifth number", "input first inger", JOptionPane.QUESTION_MESSAGE));
        //f = Double.parseDouble(JOptionPane.showInputDialog(null, " enter sixth number", "input first inger", JOptionPane.QUESTION_MESSAGE));
        //x=(a*b-c*d)/(e-f);
        //JOptionPane.showMessageDialog(null,"the value="+x,"the ouput",JOptionPane.INFORMATION_MESSAGE);
        a=Double.parseDouble(JOptionPane.showInputDialog(null,"the first dialouge box","input first inger",JOptionPane.QUESTION_MESSAGE));
        b=Double.parseDouble(JOptionPane.showInputDialog(null,"the second dialouge box","input second integar",JOptionPane.QUESTION_MESSAGE));
        x=a*b;
        JOptionPane.showMessageDialog(null,"the output is"+x,"output box",JOptionPane.INFORMATION_MESSAGE);
    }
}