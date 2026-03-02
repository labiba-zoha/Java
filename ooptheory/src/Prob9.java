import java.util.Scanner;

public class Prob9 {
    public static void main(String[] args) {
        int n;

        Scanner input = new Scanner(System.in);
        n=input.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=2*i-1;j++)
            {
                System.out.print("* ");
            }
            for(int k=1;k<=2*n-1-2*i;k++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }
        for(int i=1;i<=n-1;i++)
        {
            for(int j=1;j<=2*n-1-2*i;j++)
            {
                System.out.print("* ");
            }
            for(int k=1;k<=2*i;k++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }

    }
}
