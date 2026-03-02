import javax.swing.*;

public class Prob3 {
    public static void main(String[] args) {
         double km;
         double min;
         double sec;
         sec=Double.parseDouble(JOptionPane.showInputDialog(null,"enter the secons","the first dialougr box",JOptionPane.INFORMATION_MESSAGE));
        min=Double.parseDouble(JOptionPane.showInputDialog(null,"enter the minutes","the second dialougr box",JOptionPane.INFORMATION_MESSAGE));
km=Double.parseDouble(JOptionPane.showInputDialog(null,"enter the km","third dialouge box",JOptionPane.INFORMATION_MESSAGE));
double re=min/60;
min=re+min;
double H=min/60;
double miles=km/1.6;
double avg=miles/H;
JOptionPane.showMessageDialog(null,"the avergae in miles/hours"+avg,"the ouput box",JOptionPane.INFORMATION_MESSAGE);


    }

}
