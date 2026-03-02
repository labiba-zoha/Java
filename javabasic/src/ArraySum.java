import java.util.Scanner;

public class ArraySum
{
    public static void main(String[] args) {
        double sum=0;
        Scanner input=new Scanner(System.in);
        double[] a= new double[5];
        for(int i=0;i<a.length;i++)
        {
           a[i]=input.nextDouble();
        }
        for (int i=0;i<a.length;i++) {
            sum = sum + a[i];
        }
        System.out.println(sum);
        double avg=sum/a.length;
        System.out.println(avg);

    }
}
