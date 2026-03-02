import java.util.ArrayList;

public class Array7 {
    public static ArrayList<Integer>number=new ArrayList<>();
    public static int findSecondhighest()
    {
        int first=number.get(0);
        int second=number.get(0);
        for(int i=0;i<number.size();i++)
        {
            if(number.get(i)>first)
            {
                second=first;
                first=number.get(i);
            }
            else if(number.get(i)>second&&number.get(i)!=first)
            {
                second=number.get(i);
            }

        }
        return second;
    }
    public static int findsecondlowest()
    {
        int first=number.get(0);
        int second=number.get(0);
        for(int i=0;i<number.size();i++)
        {
            if(number.get(i)<first)
            {
                second=first;
                first=number.get(i);
            }
            else if(number.get(i)<second&&number.get(i)!=first)
            {
                second=number.get(i);
            }

        }
        return second;
    }

    public static void main(String[] args) {
        for(int i=0;i<10;i++)
        {
            number.add((int)(Math.random()*100));
        }
        System.out.println(number);
        int secondhighest=findSecondhighest();
        System.out.println(secondhighest);
        int secondlowest=findsecondlowest();
        System.out.println(secondlowest);

    }
}
