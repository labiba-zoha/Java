import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        int [][]A=new int[3][2];
        Scanner input=new Scanner(System.in);
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<2;j++)
            {
                A[i][j]=input.nextInt();
            }
        }
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<2;j++)
            {
                System.out.print(A[i][j]+" ");
            }
            System.out.println();
        }

    }
}
