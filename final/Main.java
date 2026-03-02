import java.util.*;
public class Main {
    public static ArrayList<Cricketer> cricketers = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter informations for 3 Batters:");
        for(int i =1; i<=3; i++)
        {
            System.out.println("Batter: "+ i);
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Contry: ");
            String country = sc.nextLine();
            System.out.print("Brith year: ");
            int  year = sc.nextInt();
            System.out.print("Birth month: ");
            int month = sc.nextInt();
            System.out.print("Birth date: ");
            int day = sc. nextInt();

            cricketers.add(new Batter(name, day, month, year, country));
            
        }

        System.out.println("Enter informations for 3 bowelers:");
        for(int i =1; i<=3; i++)
        {
            System.out.println("Bowler: "+ i);
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Contry: ");
            String country = sc.nextLine();
            System.out.print("Brith year: ");
            int  year = sc.nextInt();
            System.out.print("Birth month: ");
            int month = sc.nextInt();
            System.out.print("Birth date: ");
            int day = sc. nextInt();

            cricketers.add(new Batter(name, day, month, year, country));
            
        }

        for(Cricketer x: cricketers)
        {
            System.out.println(x.toString());
        }

        Collections.sort(cricketers);


    }

    public static void displayByCourntry(String country)
    {
        for(Cricketer x: cricketers)
        {
            if(x.getCountry()== country)
            System.out.println(x.toString());
        }
    }

    public static int findHighestAveBatter ()
    {
        int flag = -1;
        for(int i=0; i<cricketers.size(); i++)
        {
            if(cricketers.get(i) instanceof Batter && i+1<cricketers.size())
            {
               
                    if(cricketers.get(i).getAverage()<cricketers.get(i+1).getAverage())
                    flag = i+1;

            }

        }
        return flag;
    }
    
    public static int findHighestAveBowler ()
    {
        int flag = -1;
        for(int i=0; i<cricketers.size(); i++)
        {
            if(cricketers.get(i) instanceof Bowler&& i+1<cricketers.size())
            {
               
                    if(cricketers.get(i).getAverage()<cricketers.get(i+1).getAverage())
                    flag = i+1;

            }

        }
        return flag;
    }
}
