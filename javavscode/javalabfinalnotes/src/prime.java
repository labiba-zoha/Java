public class prime {
    public static boolean isprime(int x)
    {
        boolean flag=true;
        if(x==0||x==1)
        {
            flag=false;
        }
        for(int i=2;i<x;i++)
        {
            if(x%i==0)
            {
                flag=false;
                break;
            }
        }
        return flag;
    }

    public static int[] findarray(int num[])
    {
        int count=0;
        for(int i=0;i<num.length;i++)
        {
            if((isprime(num[i])))
            {
                count++;
            }
        }
        int c=0;
        int [] result=new int[count];
        for(int i=0;i<num.length;i++)
        {
           if(isprime(num[i])==true) {
            result[c] = num[i];
            c++;
        }
        }


        return result;

    }


    public static void main(String[] args) {

        int [] number= new int [10];
        for(int i=0;i<number.length;i++)
        {
            number[i]=(int)(Math.random()*100);
        }
        for(int y:number)
        {
            System.out.print(" "+y);
        }

        int res[]=findarray(number);
        System.out.println();
        for(int i=0;i<res.length;i++)
        {
            System.out.print(" "+res[i]);
        }


    }

}

