import java.util.ArrayList;
import java.util.Scanner;

public class pro16 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers=new ArrayList<>();
        ArrayList<Integer>res=new ArrayList<>();
        Scanner input=new Scanner(System.in);
       // int x=input.nextInt();
        for(int i=0;i<4;i++)
        {
            numbers.add(input.nextInt());
        }

        for(int i=0;i<numbers.size();i++)
        {
            boolean falg=false;
            for(int j=i+1;j<numbers.size();j++)

            {

                if(numbers.get(i)== numbers.get(j))
                {
                    falg=true;
                    break;
                }
            }
            if(falg==false) {
                res.add(numbers.get(i));

            }


        }

        System.out.println(res);

    }

}
