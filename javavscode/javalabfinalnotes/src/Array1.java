import java.util.ArrayList;
import java.util.Scanner;
//sential loop
public class Array1 {
    public static void main(String[] args) {
        int x, positovecount=0, negativecount=0;
        ArrayList<Integer>numbers=new ArrayList<>();
        Scanner input=new Scanner(System.in);
        x=input.nextInt();

        while(x!=0)
        {

                numbers.add(x);
            x=input.nextInt();



        }
        for(int i=0;i<numbers.size();i++)
        {
            if(numbers.get(i)>0)
            {
                positovecount++;
            }
            else if(numbers.get(i)<0)
            {
                negativecount++;
            }
        }
        System.out.println(positovecount);
        System.out.println(negativecount);
        int sum=0;
        for (Integer y:numbers)
        {
            sum=sum+y;
        }
        System.out.println(sum);

    }
}
