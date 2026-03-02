import java.util.Scanner;

public class GetData {
    public static void main(String[]args)
    {
        Scanner input=new Scanner(System.in);
        System.out.println("enter your name");
        String name;
        name=input.nextLine();
        int number1;
        System.out.println("enter your id");
        number1= input.nextInt();
        float number2;
        System.out.println("enter your marks");
        number2=input.nextFloat();
        System.out.println(name);
        System.out.println(number1);
        System.out.println(number2);


    }
}
