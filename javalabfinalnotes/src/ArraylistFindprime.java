import java.util.ArrayList;
import java.util.Scanner;

public class ArraylistFindprime {
    public static boolean isprime(int a)
    { boolean falg=true;
        if(a==0||a==1)
        {
            falg=false;
        }
        else
        {
            for(int i=2;i<a;i++)
            {
                if(a%i==0)
                {
                    falg=false;
                }
            }



        }
        return falg;

    }
    public static  ArrayList<Integer> findprime(ArrayList<Integer> numbers)

    {
        ArrayList<Integer> result=new ArrayList<>();
        for (int i=0;i<numbers.size();i++)
        {
            if(isprime(numbers.get(i))==true)
            {
                result.add(numbers.get(i));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> num=new ArrayList<>();
        Scanner input=new Scanner(System.in);
        for(int i=0;i<5;i++)
        {
           // num.add((int)(Math.random()*100));
            num.add(input.nextInt());
        }
        for(int i=0;i<num.size();i++)
        {
            System.out.print(" "+num.get(i));
        }
        System.out.println();
        ArrayList<Integer> primearraylist=findprime(num);
        for (int i=0;i<primearraylist.size();i++)
        {
            System.out.print(" "+primearraylist.get(i));
        }

    }
}
