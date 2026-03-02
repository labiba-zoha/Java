import javax.swing.*;

public class Pro6 {
    public static void main(String[] args) {
        int choice;
        double usd;
        double taka;
        choice=Integer.parseInt(JOptionPane.showInputDialog(null,"enter the choice"));
        switch (choice)
        {
            case 0:
                usd=Double.parseDouble(JOptionPane.showInputDialog(null,"enter the dollar","usd box"));
                taka=usd*110.39;
                JOptionPane.showMessageDialog(null,usd+"  is the taka"+taka);
                break;
            case 1:
                taka=Double.parseDouble(JOptionPane.showInputDialog(null,"enter the tka","usd box"));
                usd=taka/110.39;
                JOptionPane.showMessageDialog(null,taka+"  is the usd"+usd);
                break;
            default:
            {
                JOptionPane.showMessageDialog(null,"enter only 0and 1");
            }

        }
    }
}
