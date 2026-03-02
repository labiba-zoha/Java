import java.util.Scanner;
public class LP7 {



        public static void main(String[] args) {
            double km, M, se, H, mi, av;
            Scanner input = new Scanner(System.in);
            km = input.nextDouble();
            M = input.nextDouble();
            se = input.nextDouble();
            M = M + (se / 60);
            H = (M / 60);
            mi = km / 1.6;
            av = mi / H;
            System.out.println("the average speed=" + av);

        }
    }

