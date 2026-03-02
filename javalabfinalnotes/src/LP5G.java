import javax.swing.*;

public class LP5G {
    public static void main(String[] args) {
        double r,p,area;

        r = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter the radius", "input box", JOptionPane.QUESTION_MESSAGE));

        p=2*Math.PI*r;
        area=Math.PI*r*r;
        JOptionPane.showMessageDialog(null,"the pres= "+p,"the outputbox",JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(null,"the area= "+area,"the outputbox",JOptionPane.INFORMATION_MESSAGE);

    }
}