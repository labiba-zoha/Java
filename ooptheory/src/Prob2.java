import java.util.Scanner;

public class Prob2 {
    public static void main(String[] args) {
        int a; //we can declare public and private in class withpiy pvsm
        int b;
        int c;
        Scanner input=new Scanner(System.in);
        a=input.nextInt();
        b=input.nextInt();
        c=input.nextInt();
        if(a>b&&a>c)
        {
            System.out.println("a is greatest");
        }
        else if(b>a&&b>c)
        {
            System.out.println("b is greates");
        }
        else
        {
            System.out.println("c is greatest");
        }

    }
}
