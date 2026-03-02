import javax.swing.*;

public class LAB2P2 {
    public static void main(String[] args) {
        String s= JOptionPane.showInputDialog(null,"enter String","first dialouge box",JOptionPane.QUESTION_MESSAGE);
        JOptionPane.showMessageDialog(null,"welcome"+s,"output box",JOptionPane.INFORMATION_MESSAGE);
    }
}
