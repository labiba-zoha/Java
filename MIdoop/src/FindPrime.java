import java.util.Scanner;

public class FindPrime {
    public static boolean isprime(int x)
    {

        if(x==1||x==0)
        {
            return false;
        }
        else {
            for (int i = 2; i < x; i++) {
                if (x % i == 0) {
                    return false;

                }
            }
            return true;


        }


    }
    public  static  int [] Findprime(int [] numbers){
    int count=0;

        for(int x:numbers)
        {
            if(isprime(x)==true)
            {
                count++;
            }
        }
        int [] result=new int[count];
        int c=0;
        for(int i=0;i<numbers.length;i++)
        {

            if(isprime(numbers[i])==true)
            {
                result[c]=numbers[i];
                c++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int [] array=new int [10];
        Scanner input=new  Scanner(System.in);
        for (int i=0;i<array.length;i++)
        {
            array[i]=input.nextInt();
        }
        int [] primearray=Findprime(array);
        for(int i=0;i<primearray.length;i++)
        {
            System.out.print(" "+primearray[i]);
        }
    }
}
