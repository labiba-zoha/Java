import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Fall22file {
  public static   ArrayList<p>persons=new ArrayList<>();

  public static int findmax()
  {
      p max=persons.get(0);
      for(int i=0;i<persons.size();i++)
      {
          if(persons.get(i).age>max.age)
          {
              max=persons.get(i);
          }
      }
      int id=max.id;
      return id;
  }
    public static void main(String[] args) {
        try {
            File f = new File("C:\\Users\\asmzo\\Desktop\\integers.txt");
            Scanner sc = new Scanner(f);



            while(sc.hasNext())
            {
                String input=sc.nextLine();
                String []parts=input.split("/");

                int x=Integer.parseInt(parts[0]);
                int age=Integer.parseInt(parts[1]);
                String s=parts[2];
                persons.add(new p(x,age,s));



            }









            sc.close();
            System.out.println(findmax());
            int []p=new int[5];
            System.out.println(p.length);

        } catch (
                IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

class p{
    int id;
    int age;
    String country;

    public p(int id, int age, String country) {
        this.id = id;
        this.age = age;
        this.country = country;
    }
}