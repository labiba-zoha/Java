import java.util.Scanner;

public class LP5 {
    public static void main(String[] args) {
        double r;
        double p,area;
        Scanner input=new Scanner(System.in);
        r=input.nextDouble();
        p=2*Math.PI*r;
        area=Math.PI*r*r;
        System.out.println(p);
        System.out.println(area);

    }

}
