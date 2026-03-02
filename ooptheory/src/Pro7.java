import java.util.Scanner;

public class Pro7 {
    public static void main(String[] args) {
        int row;
        Scanner input = new Scanner(System.in);
        row=input.nextInt();
        for(int i=1;i<=row;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }

    }
}
