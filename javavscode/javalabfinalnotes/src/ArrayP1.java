import java.util.Scanner;

public class ArrayP1 {
    public static void main(String[] args) {
        int num;
        int odd = 0;
        int even = 0;
        int sum = 0;

        Scanner input = new Scanner(System.in);
        System.out.println("enter a number to");
        num = input.nextInt();
        while (num != 0) {


            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
            sum = sum + num;
            num = input.nextInt();


        }


        System.out.println("THE SUM= " + sum);
        double avg = (double) sum / (odd + even);
       // num = input.nextInt();

    }
}



