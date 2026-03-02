import java.util.Scanner;

public class Choice {
    public static void main(String[] args) {
        int choice;
        double meter,foot;
        Scanner input=new Scanner(System.in);
        System.out.println("enter one to covert meter to foot");
        System.out.println("enter two to covert foot to meter");
        choice=input.nextInt();
        switch (choice)
        {
            case 1:
                System.out.println("enter thr meter");
                meter=input.nextDouble();
                foot=3.28*meter;
                System.out.println("foot="+foot);
                break;
            case 2:
                System.out.println("enter thr foot");
                foot=input.nextDouble();
                meter=0.304*foot;
                System.out.println("meter="+meter);
                break;




        }
    }
}
