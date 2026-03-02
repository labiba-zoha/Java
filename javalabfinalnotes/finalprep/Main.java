package finalprep;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
   public static ArrayList<Cricketer>cricketerss=new ArrayList<>();
   public static void findcountry(String s)
   {
       for(int i=0;i<cricketerss.size();i++)
       {
           if(cricketerss.get(i).getCountry().equals(s))
           {
              cricketerss.get(i).information();
           }
       }
   }
   public static void highsetavg()
   {
       Cricketer max=cricketerss.get(0);
       for (int i=0;i<cricketerss.size();i++) {
           if (cricketerss.get(i) instanceof Batter) {
               if (cricketerss.get(i).getAverage() > max.getAverage()) {
                   max = cricketerss.get(i);
               }
           }
           }

       System.out.println(max.toString());
   }
    public static void lowestsetavg()
    {
        Cricketer max=cricketerss.get(0);
        for (int i=0;i<cricketerss.size();i++)
        {
            if(cricketerss.get(i) instanceof Bowler) {
                if (cricketerss.get(i).getAverage() < max.getAverage()) {
                    max = cricketerss.get(i);
                }
            }
        }
        System.out.println(max.toString());
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("enter 1 to entry");
            System.out.println("enter 0 to exit");
            int x = input.nextInt();
            if (x == 0) {
                break;
            } else if (x == 1) {
                while (true) {
                    System.out.println("enter a to add batter");
                    System.out.println("enter b to add bowler");
                    System.out.println("enter 0 toexit");
                    char w = input.next().charAt(0);
                    if (w == '0') {
                        break;
                    } else if (w == 'a') {
                        System.out.println("enter name");
                        String name = input.next();
                        System.out.println("enter year");
                        int year = input.nextInt();
                        System.out.println("enter month");
                        int month = input.nextInt();
                        System.out.println("enter day");
                        int day = input.nextInt();
                        System.out.println("enter coun");
                        String c = input.next();
                        System.out.println("enter 5 matcs score");
                        ArrayList<Integer> battes = new ArrayList<>();
                        for (int i = 0; i < 4; i++) {
                            int score = input.nextInt();
                            battes.add(score);

                        }

                        try {
                            Batter bw = new Batter(name, day, month, year, c, battes);
                            cricketerss.add(bw);
                        } catch (exceptionhard e) {
                            System.out.println(e.getMessage());
                        }


                    } else if (w == 'b') {
                        System.out.println("enter name");
                        String name = input.next();
                        System.out.println("enter year");
                        int year = input.nextInt();
                        System.out.println("enter month");
                        int month = input.nextInt();
                        System.out.println("enter day");
                        int day = input.nextInt();
                        System.out.println("enter coun");
                        String c = input.next();
                        System.out.println("enter 5 matcs score");
                        ArrayList<Integer> out = new ArrayList<>();
                        for (int i = 0; i < 4; i++) {
                            int score = input.nextInt();
                            out.add(score);

                        }
                        System.out.println("enter 5 matcs score");
                        ArrayList<Integer> taken = new ArrayList<>();
                        for (int i = 0; i < 4; i++) {
                            int score = input.nextInt();
                            taken.add(score);

                        }
                        try {
                            Bowler b = new Bowler(name, day, month, year, c, out, taken);
                            cricketerss.add(b);

                        } catch (exceptionhard e) {
                            System.out.println(e.getMessage());
                        }


                    }
                }


            }
        }


        System.out.println("printing all information");
       for (int i=0;i<cricketerss.size();i++)
       {
           cricketerss.get(i).information();
       }
        System.out.println("sorting the arraylist");
        Collections.sort(cricketerss);
        for(Cricketer c : cricketerss)
        {
            System.out.println(c.toString());
        }
        System.out.println("get hifhest score");
        highsetavg();
        System.out.println(" get lowest of batter");
        lowestsetavg();
        System.out.println("find country");
        String name=input.next();
        findcountry(name);

    }
}
