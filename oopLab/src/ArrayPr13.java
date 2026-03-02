import java.util.ArrayList;
import java.util.Scanner;

public class ArrayPr13 {
    public static ArrayList<Integer> numbers=new ArrayList<>();
    public static ArrayList<Integer> whyCsemyLifeishell(int mytarget) {
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i < numbers.size(); i++) {
            for (int j=i + 1; j < numbers.size(); j++) {
                if ((numbers.get(i) + numbers.get(j)) == mytarget) {
                    res.add(i);
                    res.add(j);
                }
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        for(int i=0;i<4;i++)
        {
            numbers.add(input.nextInt());
        }
        System.out.println("enter the target");
        int target;
        target=input.nextInt();
        ArrayList<Integer>result=new ArrayList<>();
        result=whyCsemyLifeishell(target);
            System.out.println(result);


    }
}
