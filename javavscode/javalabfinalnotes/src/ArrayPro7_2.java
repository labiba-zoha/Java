import java.util.ArrayList;

public class ArrayPro7_2 {
    public static ArrayList<Integer> numbers=new ArrayList<>();
    public static int secondhighest(){
        int first = numbers.get(0);
        int second = numbers.get(0);
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) > first) {
                second = first;
                first = numbers.get(i);
            } else if (numbers.get(i) > second && numbers.get(i) != first) {
                second = numbers.get(i);
            }
        }
        return second;
    }
    public static int smallest()
    {
        int min=numbers.get(0);
        for(int i=0;i<numbers.size();i++)
        {
            if(min>numbers.get(i))
            {

                min=numbers.get(i);
            }
        }
        return min;
    }
    public static void main(String[] args) {
        for(int i=0;i<10;i++)
        {
            numbers.add((int)(Math.random()*100));
        }
        for(int i=0;i<10;i++)
        {
            System.out.println(numbers.get(i));
        }

        int secondhigtstnumber=secondhighest();
        int smallestnum=smallest();
        System.out.println("second hight"+secondhigtstnumber);
        System.out.println("smallest number"+smallestnum);
    }


    }

