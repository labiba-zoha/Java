import java.util.Scanner;

public class TEnary {
    public static void main(String[] args) {
        char ch;
        Scanner input=new Scanner(System.in);
        ch=input.next().charAt(0);
        ch= (char) (ch>='A'&&ch<='Z'?ch+32:ch-32);
        System.out.println(ch);
    }
}
