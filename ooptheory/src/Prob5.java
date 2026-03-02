import java.util.Scanner;

public class Prob5 {
    public static void main(String[] args) {
        int sum=0;
        Scanner input =new Scanner(System.in);
        int number[]=new int[5];
        for(int i=0;i< number.length;i++)
        {
            number[i]=input.nextInt();
        }
        for (int i=0;i< number.length;i++)
        {
           sum=sum+number[i];
        }
        double avg=(float)sum/ number.length;
        System.out.println(sum);
        System.out.println(avg);



    }
}
