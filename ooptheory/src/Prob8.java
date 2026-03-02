import java.util.Scanner;

public class Prob8 {



        public static void main(String[] args) {
            int row;
            int count=1;
            Scanner input = new Scanner(System.in);
            row=input.nextInt();
            for(int i=1;i<=row;i++)
            {
                for(int j=1;j<=i;j++)
                {
                    System.out.printf("%d ",count++);
                }
                System.out.println();
            }

        }
    }


