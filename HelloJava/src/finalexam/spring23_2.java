package finalexam;

import java.util.concurrent.Callable;

public class spring23_2 {
    public static void main(String[] args) {
        Math m=new Math();
        int n=4;
        int d=0;
        try {
            System.out.println(m.divide(n,d));

        } catch (ArithmeticException e)
        {
            System.out.println(e.getMessage());

        }
        finally {
            System.out.println("completly");
        }



    }

}
class Math{
    public int divide(int a ,int b)
    {
        return a/b;
    }
}
