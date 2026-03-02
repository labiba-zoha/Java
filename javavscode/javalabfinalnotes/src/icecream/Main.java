package icecream;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Icecream> Icecreams=new ArrayList<>();
    public static boolean Alreadyexists(Icecream I)//checks duplicate in arraylist
    {
        boolean flag=false;
        for(Icecream x:Icecreams)
        {
            if(x.equals(I)==true)
            {
                flag=true;//in array;
                break;
            }
        }
        return flag;

    }
    public static Icecream findmax()//the type is object and max will be also an object so we need to return a object based on price
    {
        Icecream max=Icecreams.get(0);
        for(int i=0;i<Icecreams.size();i++)
        {
            if(Icecreams.get(i).getIcecreamPrice()>max.getIcecreamPrice())

            {
                 max=Icecreams.get(i);
            }
        }
        return max;
    }
    public static void sortbyprice()
    {
        Icecream temp;
        for(int i=0;i<Icecreams.size();i++)
        {
            for(int j=i;j<Icecreams.size();j++)
            {
                if(Icecreams.get(i).getIcecreamPrice()>Icecreams.get(j).getIcecreamPrice())
                {
                    temp=Icecreams.get(i);
                    Icecreams.set(i,Icecreams.get(j));
                    Icecreams.set(j,temp);
                }
            }
        }
    }
    public static void findcomapany(String company)
    { boolean flag=false;
        for(int i=0;i<Icecreams.size();i++)
        {
            if(Icecreams.get(i).getIcecreamCompany().equals(company))
            {
                flag=true;
                System.out.println(Icecreams.get(i).toString());
                //found;

            }
        }
        if(flag==false)
        {
            System.out.println("not found");
        }
    }
    public static int countbyflavour( String f)
    {
        int count=0;
        for(int i=0;i<Icecreams.size();i++)
        {
            if(Icecreams.get(i).getIcecreamType().equals(f))
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println("enter 1 to add");
        System.out.println("enter 0 to exit");
        Scanner input=new Scanner(System.in);
        int x;
        while(true)
        {
            x=input.nextInt();
            if(x==0)
            {
                break;
            }
            else if(x==1)
            {
                String name;
                String company;
                double price;
                System.out.println("enter the name:");
                name=input.next();
                System.out.println("enter the company");
                company=input.next();
                System.out.println("enter the price");
                price=input.nextDouble();
                Icecream I=new Icecream(name,company,price);
                if(Alreadyexists(I)==true)
                {
                    System.out.println("Already in array");
                }
                else {
                    System.out.println("icecream added to arraylist");
                    Icecreams.add(I);
                }
            }
        }
        System.out.println("listing all the icecream ");
        for(Icecream y:Icecreams)
        {
            System.out.println(y.toString());
        }
        System.out.println("the most expensive icecream");
        System.out.println(findmax().toString());
        System.out.println("sorting after price");
        sortbyprice();
        System.out.println(Icecreams.toString());
        System.out.println("enter the company name u want to seacrch");
        String y=input.next();
        findcomapany(y);

        System.out.println("enter the flavour");
        String z=input.next();
        int c=countbyflavour(z);
        System.out.println(c);




    }
}
