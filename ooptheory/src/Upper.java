import java.util.Scanner;

public class Upper {
    public static void main(String[] args) {
        char ch;
        Scanner input = new Scanner(System.in);
        ch = input.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
            System.out.println(ch);
        } else {
            ch = (char) (ch - 32);
            System.out.println(ch);
        }
    }
}