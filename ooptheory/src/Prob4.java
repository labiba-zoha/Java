import java.util.Scanner;

public class Prob4 {
    public static void main(String[] args) {
        int month = 0;
        int year=0;
        Scanner input=new Scanner(System.in);
        month=input.nextInt();
        year=input.nextInt();
        if(month==1)
        {
            System.out.println("31");
        }
        else if(month==2)
        {
            if((year%400==0)||(year%100!=0&&year%4==0))
            {
                System.out.println("29");
            }
            else
            {
                System.out.println("28");
            }

        }
        else if(month==3)
        {
            System.out.println(30);
        }
        else if(month==4)
        {
            System.out.println(30);
        }
        else if(month==4)
        {
            System.out.println(30);
        }
        else if(month==5)
        {
            System.out.println(31);
        }
        else if(month==6)
        {
            System.out.println(30);
        }
        else if(month==7)
        {
            System.out.println(31);
        }
        else if(month==8)
        {
            System.out.println(31);
        }
        else if(month==9)
        {
            System.out.println(30);
        }
        else if(month==10)
        {
            System.out.println(31);
        }
        else if(month==11)
        {
            System.out.println(30);
        }
        else if(month==12)
        {
            System.out.println(31);
        }



    }
}
