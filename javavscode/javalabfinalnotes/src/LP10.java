import javax.swing.*;

public class LP10 {
    public static void main(String[] args) {


        int x;
        x = Integer.parseInt(JOptionPane.showInputDialog(null,"enter the number","input box",JOptionPane.QUESTION_MESSAGE));


        if ((x % 2 == 0 || x % 3 == 0) && !(x % 2 == 0 && x % 3 == 0)) {
            JOptionPane.showMessageDialog(null,"true","the ouput",JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,"false","the ouput",JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
