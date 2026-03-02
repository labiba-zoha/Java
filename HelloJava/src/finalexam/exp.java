package finalexam;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] data = new int[10];



            try {
                for (int i = 0; i < 3; i++) {

                int a = sc.nextInt();
                int b = sc.nextInt();
                int c = sc.nextInt();
                data[a] = b / c;


            }} catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println(e.getMessage());
            } catch (IndexOutOfBoundsException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("done");
            }
        }
    }

