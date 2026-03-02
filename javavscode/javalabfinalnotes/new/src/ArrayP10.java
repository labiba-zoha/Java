import java.util.ArrayList;
import java.util.Scanner;

public class ArrayP10 {



        public static ArrayList<Integer> fibonacci(int n) {
            ArrayList<Integer> result = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                result.add(fibonacciRecursive(i));
            }

            return result;
        }

        public static int fibonacciRecursive(int num) {
            if (num == 1) {
                return 1;
            }
            if(num==0)
            {
                return 0;
            }

            return fibonacciRecursive(num - 1) + fibonacciRecursive(num - 2);
        }

        public static void main(String[] args) {
            int n ;
            Scanner input=new Scanner(System.in);
            n=input.nextInt();
            ArrayList<Integer> fibSequence = fibonacci(n);

            System.out.println("Fibonacci sequence of " + n + " terms:");
            System.out.println(fibSequence);
        }
    }


