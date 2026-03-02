import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static ArrayList<university>universities=new ArrayList<>();
    public  static void printalluniverietsapprevoedbyucc()
    {
        for(int i=0;i<universities.size();i++)
        {
            if(universities.get(i) instanceof privateUniversity)
            {
                if(((privateUniversity) universities.get(i)).isUgcApproved()==true)
                {
                    System.out.println(universities.get(i).toString());
                }
            }
        }
    }
    public static  void printalluniapprovedbypolitoecs() {
        for (int i = 0; i < universities.size(); i++) {
            if (universities.get(i) instanceof PublicUniversity) {
                if (((PublicUniversity) universities.get(i)).isPoliticsAllowed() == false) {
                    System.out.println(universities.get(i).toString());
                }

            }
        }
    }
    public static void findaddress(String add) {
        boolean falg = false;
        for (int i = 0; i < universities.size(); i++) {
            if (universities.get(i).getAddress().equals(add)) {
                System.out.println(universities.get(i).toString());
                falg = true;
                break;
            }


        }
        if ((falg == false)) {
            System.out.println("not found");
        }
    }
    public static void printall() {
        for(university u:universities) {
            u.printinformation();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("enter 1 to enter the system");
            System.out.println("enter o to exit");
            int x = input.nextInt();
            if (x == 0) {
                break;
            } else if (x == 1) {
                while (true) {
                    System.out.println("enter a to add public university");
                    System.out.println("enter b to add private university");
                    System.out.println("enter 0 to exit");
                    char w = input.next().charAt(0);
                    if (w == '0') {
                        break;
                    } else if (w == 'a') {
                        System.out.println("enter the public unviersity nmae");
                        String name = input.next();
                        System.out.println("enter the address");
                        String address = input.next();
                        System.out.println("entr the number of departmet");
                        int dep = input.nextInt();
                        System.out.println("enter the year of esblishmet");
                        int year = input.nextInt();
                        System.out.println("enter the month of esblishmet");
                        int month = input.nextInt();
                        System.out.println("enter the date of esblishmet");
                        int date = input.nextInt();
                        System.out.println("enter the number of halls");
                        int numbofhalls = input.nextInt();
                        System.out.println("enter is politi allowed");
                        boolean ispoli = input.nextBoolean();
                        PublicUniversity p = new PublicUniversity(name, address, dep, year, month, date, numbofhalls, ispoli);
                        universities.add(p);
                        System.out.println("suceefuly added");
                    } else if (w == 'b') {
                        System.out.println("enter the private unviersity nmae");
                        String name = input.next();
                        System.out.println("enter the address");
                        String address = input.next();
                        System.out.println("entr the number of departmet");
                        int dep = input.nextInt();
                        System.out.println("enter the year of esblishmet");
                        int year = input.nextInt();
                        System.out.println("enter the month of esblishmet");
                        int month = input.nextInt();
                        System.out.println("enter the date of esblishmet");
                        int date = input.nextInt();
                        System.out.println("enter is ugc approved");
                        boolean isapp = input.nextBoolean();
                        System.out.println("enter numberostrustmembers");
                        int numoftress = input.nextInt();
                        privateUniversity prv = new privateUniversity(name, address, dep, year, month, date, isapp, numoftress);
                        universities.add(prv);


                    }
                }


            }
        }

        while (true){
            System.out.println("enter 1 to see uni approved by Ucg");
            System.out.println("enter 2 to see uni whre politices is not apprived");
            System.out.println("enter 3 to see sorted arry");
            System.out.println("enter 4 to find a address of a uni");
            System.out.println("enter 5 to print every details of the listed universites");
            System.out.println("enter 0 to exit");
            int w=input.nextInt();
            if(w==0)
            {
                break;
            } else if (w==1)
            {
                System.out.println(" To see uni approved by Ucg");
                printalluniverietsapprevoedbyucc();

            } else if (w==2)
            {
                System.out.println(" to see uni whre politices is not apprived");
                printalluniapprovedbypolitoecs();

            } else if (w==3)
            {
                Collections.sort(universities);
                System.out.println("after sorting");
                for(university u:universities)
                {
                    System.out.println(u.toString());
                }
            } else if (w==4)
            {
                System.out.println("enter an address");
                String add= input.next();
                findaddress(add);
            }
            else if (w==5)
            {
                System.out.println("to see all detail");
                printall();
            }
        }







    }


    }

