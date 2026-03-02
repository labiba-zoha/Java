import java.util.ArrayList;
import java.util.Scanner;

public class ArrayPro12 {
    public static ArrayList<Integer> numbers=new ArrayList<>();
    public static boolean Arrayishell()

    {
        boolean flag=false;
        for(int i=0;i<numbers.size();i++)
        {
            for(int j=i+1;j< numbers.size();j++)
            {
                if(numbers.get(i)==numbers.get(j))
                {
                    flag=true;
                    break;
                }
            }
        }
        return flag;
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        for(int i=0;i<5;i++)
        {
            numbers.add(input.nextInt());
        }
        boolean res=Arrayishell();
        System.out.println(res);
    }
}
