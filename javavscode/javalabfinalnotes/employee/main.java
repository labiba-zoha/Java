package employee;

import Hospital.indoorpatient;
import Hospital.outdoorPatient;
import Hospital.patient;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Scanner;

public class main {
    public static ArrayList<Employee> employees = new ArrayList<>();

    public static boolean alreadyexits(Employee e) {
        boolean falg = false;

        for (Employee e1 : employees) {
            if (e1.getId().equals(e.getId())) {
                falg = true;
                break;
            }
        }
        return falg;
    }

    public static void findbirthyear(int year) {
        boolean flag = false;
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getDateofbirth().get(Calendar.YEAR) == year) {

                employees.get(i).printinfo();
                flag = true;

            }

        }
        if (flag == false) {
            System.out.println("No one such year exits");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("enter 1 to enter");
            System.out.println("enter 0 to exit");
            int x = input.nextInt();
            if (x == 0) {
                break;
            } else if (x == 1) {
                while (true) {
                    System.out.println("enter a to input fulltime employee");
                    System.out.println("enter b to input partime employee");
                    System.out.println("enter 0 to exit");
                    char c = input.next().charAt(0);
                    if (c == '0') {
                        break;
                    } else if (c == 'a') {
                        System.out.println("inside fulltim employee");
                        System.out.println("enter the name");
                        String name = input.next();
                        System.out.println("enter the id");
                        String id = input.next();
                        System.out.println("enter the date of birth like date 5,6");
                        int day = input.nextInt();
                        System.out.println("enter the month of birth like ");
                        int month = input.nextInt();
                        System.out.println("enter the year of the birth");
                        int year = input.nextInt();
                        System.out.println("enter the monthy salry");
                        double salary = input.nextDouble();
                        FulltimeEmployee f = new FulltimeEmployee(name, id, day, month, year, salary);
                        if (alreadyexits(f) == true) {
                            System.out.println("alreay in the list");
                        } else {
                            employees.add(f);
                        }


                    } else if (c == 'b') {
                        System.out.println("inside fulltim employee");
                        System.out.println("enter the name");
                        String name = input.next();
                        System.out.println("enter the id");
                        String id = input.next();
                        System.out.println("enter the date of birth like date 5,6");
                        int day = input.nextInt();
                        System.out.println("enter the month of birth like ");
                        int month = input.nextInt();
                        System.out.println("enter the year of the birth");
                        int year = input.nextInt();
                        System.out.println("enter the hours");
                        double hour = input.nextDouble();
                        System.out.println("enter the hourly rate");
                        double rate = input.nextDouble();
                        ParttimeEmployee p = new ParttimeEmployee(name, id, day, month, year, hour, rate);
                        if (alreadyexits(p) == true) {
                            System.out.println("already in the list");
                        } else {
                            employees.add(p);
                        }
                    }


                }
            }
        }
        while (true) {
            System.out.println("enter 1 to see all the info including the salry");
            System.out.println("enter 2 to employees of a certain age (parameter is year)");
            System.out.println("enter 3 to see the sorted arraylist based on salary");
            System.out.println("enter 0 to exit");
            int w = input.nextInt();
            if (w == 0) {
                break;
            }
            else if (w == 1) {
                for(Employee e:employees)
                {
                    e.printinfo();
                }


            }
            else if (w==2) {
                System.out.println("ente the birth year");
                int year=input.nextInt();
                findbirthyear(year);

            } else if (w==3)
            {
                System.out.println("the sorted arraylist in ascding oder based on salry");
                Collections.sort(employees);
                for (Employee e:employees)
                {
                    e.printinfo();
                }
            }

        }
    }
}
