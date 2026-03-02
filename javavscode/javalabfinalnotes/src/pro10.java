import java.util.ArrayList;
import java.util.Scanner;

public class pro10 {
    public static ArrayList<Integer>fib=new ArrayList<>();
    public static int isfib(int num)
    {
        if(num==1)
            return 1;
        if(num==0)
            return 0;
        return isfib(num-1)+isfib(num-2);


    }
    public static ArrayList<Integer> findfib(int n)
    { ArrayList<Integer> res=new ArrayList<>();
        int x;
        for(int i=0;i<n;i++)
        {
           res.add(isfib(i));
        }
        return res;
    }

    public static void main(String[] args) {
        ArrayList<Integer> fibseries=new ArrayList<>();
        Scanner input=new Scanner(System.in);
        int term=input.nextInt();
        fibseries=findfib(term);
        System.out.println(fibseries);

    }
}
