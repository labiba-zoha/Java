import java.util.ArrayList;
import java.util.Scanner;


public class prob8main {

    public static  ArrayList<pro8>students=new ArrayList<>();
    //based on score
    public static void sort()
    {
        for(int i=0;i<students.size();i++)
        {
            for (int j=i;j<students.size();j++)
            {
                if(students.get(i).score<students.get(j).score)
                {
                    pro8 temp=students.get(i);
                    students.set(i,students.get(j));
                    students.set(j,temp);
                }
            }
        }

    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        int x;
        String name;
        int marks;

        x=input.nextInt();
        for(int i=0;i<x;i++)
        {
            name= input.next();
            marks=input.nextInt();
            pro8 b=new pro8(name,marks);
            students.add(b);

        }
        sort();
        for(pro8 y:students)
        {
            System.out.println(y.toString());
        }


    }

}
