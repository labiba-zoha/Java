import java.util.Scanner;
public class LP10G {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x;
        x = input.nextInt();

        if ((x % 2 == 0 || x % 3 == 0) && !(x % 2 == 0 && x % 3 == 0)) {
            System.out.println("True");
        } else {
            System.out.println("false");
        }

    }
}



