import java.util.ArrayList;
import java.util.Scanner;

public class ArrayP3
{

public static int Best(ArrayList<Integer>num)
{    int max=0;
    for(int i=0;i<num.size();i++)
    {
        if(num.get(i)>max)

        {
            max=num.get(i);
        }
    }
    return max;
}
    public static char getGrade(int score,int best){

        char temp;
        if(score>=(best-10))
            temp='A';
        else if(score>=(best-20))
            temp='B';
        else if(score>=(best-30))
            temp='C';
        else if(score>=(best-40))
            temp='D';
        else
            temp='F';
        return temp;


    }

public static void main(String[] args) {
        ArrayList<Integer>numbers=new ArrayList<>();
    Scanner input = new Scanner(System.in);
    int index=input.nextInt();
    int best;
    for(int i=0;i<index;i++)
    {
        numbers.add(input.nextInt());
    }
    best=Best(numbers);
    for (int i=0;i<numbers.size();i++)
    {
        System.out.println("student "+i+"score is"+numbers.get(i)+"and grade is"+getGrade(numbers.get(i),best));
    }




    }
}
