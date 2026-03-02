import javax.swing.*;

public class LP11G {
    public static void main(String[] args) {
        long minutes;
        minutes=Long.parseLong(JOptionPane.showInputDialog(null,"enter the mintues","input box",JOptionPane.QUESTION_MESSAGE));
        long days = minutes / (60 * 24);
        long years = days / 365;
        days %= 365;
        JOptionPane.showMessageDialog(null, minutes + " minutes is approximately " + years + " years and " + days + " days.","ouputbox",JOptionPane.QUESTION_MESSAGE);
    }
}
