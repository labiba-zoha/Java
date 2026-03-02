import javax.swing.*;

public class prob4 {
    public static void main(String[] args) {
        int x;
        x=Integer.parseInt(JOptionPane.showInputDialog(null,"the x","the input box",JOptionPane.QUESTION_MESSAGE));
        if((x%2==0||x%3==0)&&!(x%2==0&&x%3==0))
        {
            JOptionPane.showMessageDialog(null,"True");
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Falise");
        }

    }
}
