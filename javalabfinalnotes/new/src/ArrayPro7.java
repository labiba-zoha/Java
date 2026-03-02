import java.util.ArrayList;

public class ArrayPro7 {
   public static ArrayList<Integer>numbers=new ArrayList<>();
   public static int secondhighest()
   {
      for(int i=0;i<numbers.size();i++)
      {
          for(int j=i;j<numbers.size();j++)
          {
              int temp=numbers.get(i);
              numbers.set(i, numbers.get(j));
              numbers.set(j,temp);
          }
      }
      return numbers.get(numbers.size()-2);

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
        System.out.println("second hight"+secondhigtstnumber);

    }
}
