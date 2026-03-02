import javax.swing.*;

public class L14G {
    public static void main(String[] args) {
        double p,q,x,y,r,dis;
        p=Double.parseDouble(JOptionPane.showInputDialog(null,"enter p"));
        q=Double.parseDouble(JOptionPane.showInputDialog(null,"enter q"));
        r=Double.parseDouble(JOptionPane.showInputDialog(null,"enter r"));
        x=Double.parseDouble(JOptionPane.showInputDialog(null,"enter x"));
        y=Double.parseDouble(JOptionPane.showInputDialog(null,"enter y"));
         dis = Math.sqrt(Math.pow(x - p, 2) + Math.pow(y - q, 2));
        if(dis<=r)
        {
            JOptionPane.showMessageDialog(null,"inside the circle");
        }
        else {
            JOptionPane.showMessageDialog(null,"outside the circle");
        }




    }
}
