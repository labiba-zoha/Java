import javax.swing.*;


public class LPG9 {
    public static void main(String[] args) {


    double C,F;

    C=Double.parseDouble(JOptionPane.showInputDialog(null,"enter celcus","input box",JOptionPane.QUESTION_MESSAGE));

    F=(9.0/5.0)*C+32;
    JOptionPane.showMessageDialog(null,"the farhentie= "+F,"the ouputbox",JOptionPane.INFORMATION_MESSAGE);
    }
}



