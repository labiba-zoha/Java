public class Arrayfindeven {
    public static boolean isEven(int x)
    {  boolean flag=false;
        if(x%2==0)
        {
            flag=true;
        }
        return flag;
    }
    public static int [] geteven(int [] numbers)
    {  int count=0;
        for(int x:numbers)
        {
            if(isEven(x)==true)
            {
                count++;
            }
        }
        int [] result=new int[count];
        int c=0;
        for(int i=0;i<numbers.length;i++)
        {
            if(isEven(numbers[i])==true)
            {
                result[c]=numbers[i];
                c++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int [] evenarray=new int[10];
        for(int i=0;i<evenarray.length;i++)
        {
            evenarray[i]=(int)(Math.random()*100);

        }
        //printing array
        for(int x:evenarray)
        {
            System.out.print(" "+x);
        }
        System.out.println();

        int [] newarray= geteven(evenarray);
        for (int x:newarray)
        {
            System.out.print(" "+x);
        }

    }

}
