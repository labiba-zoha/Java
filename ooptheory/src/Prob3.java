import java.util.Scanner;

public class Prob3 {
    public static void main(String[] args) {
        float x;
        Scanner input=new Scanner(System.in);
        x=input.nextFloat();
        if(x>0)
        {
            System.out.println("x is posivite");

        }
        else if(x==0)
        {
            System.out.println("x is o");
        }
        else
        {
            System.out.println("x is nehative");
        }
        if(Math.abs(x)<1)
        {
            System.out.println("small");
        }
        if(Math.abs(x)>1000000)
        {
            System.out.println("large");
        }

    }
}
