import javax.swing.*;
class SampleGUI {
    public static void main(String[] args){
        String name = JOptionPane.showInputDialog (null, "Enter your name: ",
            "Input",JOptionPane.QUESTION_MESSAGE);
        
        JOptionPane.showMessageDialog (null, "Hello " + name,
            "Output",JOptionPane.INFORMATION_MESSAGE);
    }
}