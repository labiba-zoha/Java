import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist1 {
    public static int findbest(ArrayList<Integer>numbers)
    {
        int max=numbers.get(0);
        for(int i=0;i<numbers.size();i++)
        {
            if(numbers.get(i)>max)
            {
                max=numbers.get(i);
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
        ArrayList<Integer>number=new ArrayList<>();
        //int score;
        int best=0;
        for(int i=0;i<num;i++)
        {
            number.add(input.nextInt()) ;
        }
        for(int i=0;i<number.size();i++)
        {
            best=findbest(number);
        }
        for (int i=0;i<number.size();i++)
        {
            System.out.println("student "+i+" score is "+number.get(i)+"abd grade is"+findgrad(number.get(i),best));
        }
    }
}
