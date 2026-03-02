package finalexam;

import java.util.Scanner;

public class Exceptiontest {
    public static void main(String[] args) {
        calcutator obj=new calcutator();
        try {
            obj.divide();
        }catch (ArithmeticException e)
        {
            System.out.println(e.getMessage());

        }
        finally {
            System.out.println("exception handeled succefuly");
        }
        try {
            obj.displayname();
        }catch (NullPointerException e)
        {
           System.out.println(e.getMessage());

        }
        finally {
            System.out.println("exception handeld succesfuly");
        }
    }

}
class calcutator{
    String name=null;
    int num1;
    int num2;
    public calcutator()
    {
        Scanner input=new Scanner(System.in);
        num1=input.nextInt();
        num2=input.nextInt();
    }
    public void divide()
    {
        System.out.println(num1/num2);
    }
    public  void displayname()
    {
        System.out.println(name.length());
    }


}
