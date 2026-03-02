import java.util.ArrayList;
import java.util.Scanner;

public class prob13 {
    public static void main(String[] args) {
        ArrayList<Integer>numbers=new ArrayList<>();
        ArrayList<Integer>res=new ArrayList<>();
        Scanner input=new Scanner(System.in);
        int x=input.nextInt();
        for(int i=0;i<4;i++)
        {
            numbers.add(input.nextInt());
        }
        for(int i=0;i<numbers.size();i++)
        {
            for(int j=i+1;j<numbers.size();j++)
            {
                if(numbers.get(i)+numbers.get(j)==x)
                {
                    res.add(i);
                    res.add(j);
                }
            }
        }
        System.out.println(res);
    }
}
