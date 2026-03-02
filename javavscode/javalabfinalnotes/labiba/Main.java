package icecreamproject;


import java.util.ArrayList;
import java.util.Scanner;



public class Main {
    public static ArrayList<Icecream> icecreams = new ArrayList<Icecream>();
    public static boolean alreadyExists(Icecream I){
        boolean flag = false;
        for(Icecream x: icecreams){
            if(x.equals(I)){
                flag = true;
                break;
            }
        }
        return flag;
    }
    public static Icecream findMaxIcecream(){
       
        Icecream max=icecreams.get(0);
        for(Icecream x:icecreams)
        {
            if(x.getIcecreamPrice()>max.getIcecreamPrice())
            {
                  
                   max=x;
            }
        }
        return max;



    }
    public static void printByCompany(String comapny){

        boolean flag=false;
        for(Icecream y:icecreams)
        {
                 if(y.getIcecreamCompany().equalsIgnoreCase(comapny))
                 {
                      System.out.println(y.toString());
                      flag=true;
                 }
        }
        if(flag==false)
        {
            System.out.println("company not found");
        }
        
    }
     public static void sortByprice()
   {
        for(int i=0;i<icecreams.size();i++)
        {
            for(int j=i;j<icecreams.size();j++)
            {
                  if(icecreams.get(i).getIcecreamPrice()>icecreams.get(j).getIcecreamPrice())
                  {

                    Icecream temp=icecreams.get(i);
                    icecreams.set(i,icecreams.get(j));
                    icecreams.set(j, temp);

                  }
            }

                            
        }
        
    }
    public static int countByflavor(String flavor){
          int count=0;
    
        for(Icecream z:icecreams)
        {
            if(z.getIcecreamType().equalsIgnoreCase(flavor))
            {
                 count++;
            }
        }
        return count;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Icecream I1 = new Icecream("Vanilla", "Polar", 250.0);
        // Icecream I2 = new Icecream("Vanilla", "Igloo", 280.0);
        // System.out.println(I1.compareTo(I2));
        
        while (true) {
            System.out.println("1. Entry\n0. Exit");
            int x = input.nextInt();
            if (x == 0) {
                break;
            } else if (x == 1) {
                System.out.println("Type: ");
                String type = input.next();
                System.out.println("Company: ");
                String company = input.next();
                System.out.println("Price: ");
                double price = input.nextDouble();
                Icecream I = new Icecream(type, company, price);
                if(alreadyExists(I)){
                    System.out.println("The item already exists in the arraylist!");
                }
                else{
                    icecreams.add(I);
                    System.out.println("Item added successfully!");
                }
            }
        }
        System.out.println("before sorting");
        for (Icecream I : icecreams) {
            System.out.println(I.toString());
        }
        System.out.println(findMaxIcecream());
        System.out.println("Enter the comapny name you want to search: ");
        String company = input.next();
        printByCompany(company);
        String flavor=input.next();
        int z=countByflavor(flavor);
        System.out.println(z);
         System.out.println("after sorting");
         sortByprice();
         for (Icecream I : icecreams) {
            System.out.println(I.toString());
        }


    }
}
