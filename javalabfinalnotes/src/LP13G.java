import javax.swing.*;

public class LP13G {
    public static void main(String[] args) {
        int choice;
        double taka,dollar;
        choice =Integer.parseInt(JOptionPane.showInputDialog(null,"enter choice (0 to convert USD to BD  or 1 to BD to USD","INPUT BOX",JOptionPane.INFORMATION_MESSAGE));
        switch(choice)
        {
            case 0:
            {
                dollar=Double.parseDouble(JOptionPane.showInputDialog(null,"enter UsD dollar"));
                taka=dollar*110.22;
                JOptionPane.showMessageDialog(null,"taka amout= "+taka);


            }
            case 1:
            {
                taka=Double.parseDouble(JOptionPane.showInputDialog(null,"enter BD Taka"));
                dollar=taka/110.22;
                JOptionPane.showMessageDialog(null," USD= "+dollar);


            }

        }


    }
}
