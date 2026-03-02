import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist4 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int x;
        ArrayList<Integer> num=new ArrayList<>();
        while(true)
        {  x=input.nextInt();
            if(x==0)
            {
                break;
            }
            if(x>=1&&x<=100)
            {
                num.add(x);
            }

        }
        for(int i=0;i<num.size();i++)
        {
            int count=0;
            for(int j:num)
            {
                if(i==j)
                {
                    count++;
                }
            }
            if(num.get(i)>0)
            {
                System.out.println( i +" "+count);
            }
        }
    }
}
