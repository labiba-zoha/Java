
import java.util.Scanner;
import java.util.ArrayList;
public class ArrayL {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
       numbers.add(1, 25);
        numbers.add(4, 100);
        System.out.println(numbers.get(3));
        numbers.set(4, 58);
        for (Integer a : numbers) {
            System.out.println(a);
        }
        System.out.println("After deleting: ");
        numbers.remove(0);
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }
        ArrayList<Integer> num=new ArrayList<Integer>();
        for(int i=0;i<5;i++)
        {
            num.add( input.nextInt());
        }
        for (int i = 0; i < num.size(); i++) {
            System.out.println(num.get(i));
        }


    }
}
