import java.util.Scanner;

public class LABPro4 {
    public static void main(String[] args) {
        double a,b,c,d,e,f,x;
        Scanner input=new Scanner(System.in);
        a=input.nextDouble();
        b=input.nextDouble();
        c=input.nextDouble();
        d=input.nextDouble();
        e=input.nextDouble();
        f=input.nextDouble();
        x=(a*b-c*d)/(e-f);
        System.out.println(x);

    }
}
