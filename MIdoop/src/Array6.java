import java.util.ArrayList;
import java.util.Scanner;

public class Array6 {
   public static ArrayList<Integer>num=new ArrayList<>();

    public static ArrayList<Integer> isdis()
    {
        int x;
        Scanner input=new Scanner(System.in);
        ArrayList<Integer>res=new ArrayList<>();
        for(int i=0;i<num.size();i++)
        {
            x=input.nextInt();
            if(x!= num.get(i))
            {
                res.add(x);
            }
        }
        return res;
    }



    public static void main(String[] args) {


        for(int i=0;i<5;i++)
        {
            num.add((int)(Math.random()*100));
        }
        System.out.println(num);
        ArrayList<Integer>dis=new ArrayList<>();
        dis=isdis();




        System.out.println(dis);

    }
}
