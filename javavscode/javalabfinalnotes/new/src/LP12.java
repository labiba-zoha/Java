import javax.swing.*;

public class LP12 {
    public static void main(String[] args) {

        double a;
        double b;
        double c;

        a = Double.parseDouble(JOptionPane.showInputDialog(null,"enter a","inputbox",JOptionPane.INFORMATION_MESSAGE));

        b=Double.parseDouble(JOptionPane.showInputDialog(null,"enter b","inputbox",JOptionPane.QUESTION_MESSAGE));
        c=Double.parseDouble(JOptionPane.showInputDialog(null,"enter c","inputbox",JOptionPane.QUESTION_MESSAGE));
        double root1 ,root2;
        double D=-b*b+4*a*c;
        if(D>0)
        {
            root1=(-b+Math.sqrt(D))/(2*a);
            root2=(-b-Math.sqrt(D))/(2*a);
            JOptionPane.showMessageDialog(null,"the first root= "+root1+"the second root= "+root2,"output box",JOptionPane.INFORMATION_MESSAGE);

        }
        else if(D==0)
        {
            root1=(-b)/(2*a);
            root2=(-b)/(2*a);
            JOptionPane.showMessageDialog(null,"the first root= "+root1+"the second root= "+root2,"output box",JOptionPane.INFORMATION_MESSAGE);

        }
        else
        {

            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-D) / (2 * a);
            root1=realPart+imaginaryPart;
            root2=realPart-imaginaryPart;
            JOptionPane.showMessageDialog(null,"the first root= "+root1+"the second root= "+root2,"output box",JOptionPane.INFORMATION_MESSAGE);


        }

    }
}
