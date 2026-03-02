import java.util.Scanner;

public class Prob6 {
    public static void main(String[] args) {
        int term;
        int cube;
        Scanner input = new Scanner(System.in);
        term=input.nextInt();
        int i;
        for( i=0;i<=term;i++)
        {
            cube=i*i*i;
            System.out.println("the numer is " +i +"and the cube is "+cube);
        }

    }
}
