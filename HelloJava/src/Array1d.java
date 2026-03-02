import java.util.Scanner;

public class Array1d {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int []num=new int[5];
        int sum=0;
        for(int x:num)
        {
            x=input.nextInt();
            sum=sum+x;

        }
        System.out.println(sum);


    }
}


