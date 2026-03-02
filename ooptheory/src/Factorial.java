import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        int n;
        Scanner input=new Scanner(System.in);
        n=input.nextInt();
        int fact=1;
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            fact=fact*i;
            sum=sum+fact;

        }
        System.out.println(sum);
    }
}
