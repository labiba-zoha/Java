import java.util.Scanner;
public class LP12G {
    public static void main(String[] args) {


        double a;
        double b;
        double c;
        Scanner input = new Scanner(System.in);
        a = input.nextDouble();
        b=input.nextDouble();
        c=input.nextDouble();
        double root1 ,root2;
        double D=-b*b+4*a*c;
        if(D>0)
        {
            root1=(-b+Math.sqrt(D))/(2*a);
            root2=(-b-Math.sqrt(D))/(2*a);
            System.out.println("root= "+root1+" and root2= "+root2);

        }
        else if(D==0)
        {
            root1=(-b)/(2*a);
            root2=(-b)/(2*a);
            System.out.println("root= "+root1+" and root2= "+root2);

        }
        else
        {

            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-D) / (2 * a);
            root1=realPart+imaginaryPart;
            root2=realPart-imaginaryPart;
            System.out.println("root= "+root1+" and root2= "+root2);


        }
    }
}








