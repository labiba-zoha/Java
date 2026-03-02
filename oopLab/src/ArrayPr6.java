import java.util.ArrayList;
import java.util.Scanner;

public class ArrayPr6{
    public static void main(String[] args) {
        ArrayList<Integer>num=new ArrayList<>();
        ArrayList<Integer>result=new ArrayList<>();
        Scanner input = new Scanner(System.in);
        for(int i=0;i<10;i++)
        {
            num.add((int) (Math.random() * 100));
        }
        for (int i=0;i<num.size();i++)
        {

            System.out.println(num.get(i));
        }

        int number;
        for(int i=0;i<10;i++)
        { boolean flag=true;
            number=input.nextInt();
            if(number!=num.get(i))
            {
                 result.add(number);
            }

        }
        for (int i=0;i<result.size();i++)
        {

            System.out.println(result.get(i));
        }

    }
}
