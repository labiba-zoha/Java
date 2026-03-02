import java.util.Scanner;

public class ArithmaticOperator {
    public static void main(String[] args)
    {
        int number1,number2,result;
        float result2;
        Scanner input=new Scanner(System.in);
        number1=input.nextInt();
        number2=input.nextInt();
        result=number1+number2;
        System.out.println("sum="+result);
        result=number1-number2;
        System.out.println("sub="+result);
        result=number1*number2;
        System.out.println("mul="+result);
       result2 =(float)number1/number2;




        System.out.println(result2+"div");
    }


}
