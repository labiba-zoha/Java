import java.util.ArrayList;

public class SimpleArrayList {
    public static  boolean isPrime(int n)
    {
        if(n==0||n==1)
            return false;
        else {
            for(int i=2;i<n;i++)
            {
                if(n%i==0)
                {

                    return false;
                }
            }
            return true;
        }
    }
    public static ArrayList<Integer>getPrime(ArrayList<Integer>num) {
        ArrayList<Integer> res = new ArrayList<Integer>();
        for (Integer a : num) {
            if (isPrime(a) == true) {
                res.add(a);//store to array
            }
        }
        return res;
    }
    public static void main(String[] args)
    {
        ArrayList<Integer>numbers=new ArrayList<Integer>();
        for(int i=0;i<10;i++)
        {
            numbers.add((int)(Math.random()*100));

        }
        System.out.println("Original ArrayList: ");
        for(int i=0; i<numbers.size(); i++){
            System.out.println(numbers.get(i));
        }
        ArrayList<Integer> r=getPrime(numbers);
        System.out.println("Prime numbers are: ");
        for(int i=0;i<r.size();i++)
        {
            System.out.println(r.get(i));
        }



    }
}
