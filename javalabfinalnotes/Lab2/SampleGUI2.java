import javax.swing.*;
class SampleGUI2 {
    public static void main(String[] args){
        int first = Integer.parseInt(JOptionPane.showInputDialog (null,
            "Enter first integer", "Input first integer",
            JOptionPane.QUESTION_MESSAGE));
        
        int second = Integer.parseInt(JOptionPane.showInputDialog (null,
            "Enter second integer", "Input second integer",
            JOptionPane.QUESTION_MESSAGE));
        
        int sum = first + second;
        // System.out.println(first + " + " + second + " = " + sum);
        JOptionPane.showMessageDialog(null, first + " + " +
            second + " = " + sum, "Result",
            JOptionPane.INFORMATION_MESSAGE);
    }
}