import java.util.ArrayList;
import java.util.Scanner;

public class prob12 {
    public static void main(String[] args) {
        ArrayList<Integer>number=new ArrayList<>();

        Scanner input=new Scanner(System.in);
        for(int i=0;i<4;i++)
        {
            number.add(input.nextInt());
        }
        System.out.println(number);
        boolean flag=false;
        for(int i=0;i<number.size();i++)
        {
            for(int j=i+1;j<number.size();j++)
            {
                if(number.get(i)==number.get(j))
                {
                    flag=true;
                }
            }
        }
        System.out.println(flag);
    }
}
