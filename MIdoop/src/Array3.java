import java.util.Scanner;

public class Array3 {
    public static int findbest(int [] numbers)
    {
        int max=numbers[0];
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]>max)
            {
                max=numbers[i];
            }
        }
        return max;
    }
    public  static char findgrad(int score,int bestmark)
    { char temp;
        if(score>=(bestmark-10))
        {
            temp='A';
        }
        else if(score>=(bestmark-20))
        {
            temp='B';
        }
        else if(score>=(bestmark-30))
        {
            temp='c';
        }
        else if(score>=(bestmark-40))
        {
            temp='D';
        }
        else
        {
            temp='F';
        }
        return temp;
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int [] number=new int[num];
        //int score;
        int best=0;
        for(int i=0;i<number.length;i++)
        {
           number[i]=input.nextInt() ;
        }
        for(int i=0;i<number.length;i++)
        {
             best=findbest(number);
        }
        for (int i=0;i<number.length;i++)
        {
            System.out.println("student "+i+" score is "+number[i]+"abd grade is"+findgrad(number[i],best));
        }
    }
}
