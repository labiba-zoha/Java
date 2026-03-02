import java.util.ArrayList;
import java.util.Scanner;

public class Arraypro16 {
    public static ArrayList<Integer> numbers=new ArrayList<>();
    public static ArrayList<Integer> deletduplicate() {
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < numbers.size(); i++) {
            boolean flag=false;
            for (int j = i + 1; j < numbers.size(); j++) {
                if (numbers.get(i) == numbers.get(j)) {
                    flag=true;
                    break;

                }

            }
            if(flag==false)
            {
                res.add(numbers.get(i));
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

                ArrayList<Integer>result=new ArrayList<>();
                result=deletduplicate();

                    System.out.println(result);


            }
        }

