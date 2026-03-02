import java.util.ArrayList;
import java.util.Scanner;

public class fib {
    public static ArrayList<Integer> numbers=new ArrayList<>();
    public static int isfib(int x)
    {
        if(x==1)
            return 1;
        if(x==0)
            return 0;
        return isfib(x-1)+isfib(x-2);
    }
    public static ArrayList<Integer> fibsereis(int n){

        ArrayList<Integer>res=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            res.add(isfib(i));
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int x;
        x=input.nextInt();
        ArrayList<Integer> fib=fibsereis(x);
        for( int y :fib)
        {
            System.out.println(" "+y);
        }
    }
}
