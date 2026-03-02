import javax.swing.*;

public class LPG7 {
    public static void main(String[] args) {
        double km, M, se, H, mi, av;
        km=Double.parseDouble(JOptionPane.showInputDialog(null,"the km","input box",JOptionPane.QUESTION_MESSAGE));
        M=Double.parseDouble(JOptionPane.showInputDialog(null,"the mintues","input box",JOptionPane.QUESTION_MESSAGE));
        se=Double.parseDouble(JOptionPane.showInputDialog(null,"the seconds","input box",JOptionPane.QUESTION_MESSAGE));
        M = M + (se / 60);
        H = (M / 60);
        mi = km / 1.6;
        av = mi / H;
        JOptionPane.showMessageDialog(null,"the result="+av,"the output",JOptionPane.INFORMATION_MESSAGE);
    }
}
