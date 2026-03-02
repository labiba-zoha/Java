import javax.swing.*;

public class Prob2 {
    public static void main(String[] args) {
        long minutes;
        long days;
        long years;
minutes=Long.parseLong(JOptionPane.showInputDialog(null,"enter the minutes","the dialouge box",JOptionPane.QUESTION_MESSAGE));
days=minutes/(24*60);
years=days/365;
days=days%365;
JOptionPane.showMessageDialog(null,minutes+" "+" is approti is"+years+"and"+days,"the ouput box",JOptionPane.INFORMATION_MESSAGE);
    }

}
