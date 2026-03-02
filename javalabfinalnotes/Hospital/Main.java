package Hospital;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static ArrayList<patient> patients = new ArrayList<>();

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
                    System.out.println("enter a to input outdoor patients");
                    System.out.println("enter b to input indoor patients");
                    System.out.println("enter 0 to exit");
                    char c = input.next().charAt(0);
                    if (c == '0') {
                        break;
                    }
                    else if (c == 'a') {
                        System.out.println("outdoor patient");
                        System.out.println("enter the patients name");
                        String name=input.next();
                        System.out.println("enter the patients birth yera");
                        int year=input.nextInt();
                        System.out.println("enter the patients birth month");
                        int month=input.nextInt();
                        System.out.println("enter the patients birth date/day like 5 ,6 etc");
                        int date=input.nextInt();
                        System.out.println("enter the patient systolics");
                        double sis=input.nextDouble();
                        System.out.println("enter the patien dialoysis");
                        double dis=input.nextDouble();
                        System.out.println("enter the patients diatatiespoint");
                        double point=input.nextDouble();
                        System.out.println("enter the patient specilaty");
                        String spe=input.next();
                        System.out.println("enter the patients consultation fee");
                        double fee=input.nextInt();
                        outdoorPatient ou=new outdoorPatient(name,sis,dis,point,year,month,date,spe,fee);
                        patients.add(ou);







                    }
                    else if (c=='b') {
                        System.out.println("indoor patient");
                        System.out.println("enter the patients name");
                        String name=input.next();
                        System.out.println("enter the patients birth yera");
                        int year=input.nextInt();
                        System.out.println("enter the patients birth month");
                        int month=input.nextInt();
                        System.out.println("enter the patients birth date/day like 5 ,6 etc");
                        int date=input.nextInt();
                        System.out.println("enter the patient systolics");
                        double sis=input.nextDouble();
                        System.out.println("enter the patien dialoysis");
                        double dis=input.nextDouble();
                        System.out.println("enter the patients diatatiespoint");
                        double point=input.nextDouble();
                        System.out.println("enter the patients admission year");
                        int admissionyear=input.nextInt();
                        System.out.println("enter the patients admiison month");
                        int admissionmonth=input.nextInt();
                        System.out.println("enter the patients admission in hospital date/day like 5 ,6 etc");
                        int admissionday=input.nextInt();
                        System.out.println("enter the bed no");
                        int bed=input.nextInt();
                        System.out.println("enter the daiy fee");
                        double feesdaliy=input.nextDouble();
                        indoorpatient pu=new indoorpatient(name,sis,dis,point,year,month,date,bed,feesdaliy,admissionyear,admissionmonth,admissionday);
                        patients.add(pu);



                    }
                }

            }

        }
        while (true) {
            System.out.println("enter 1 to see the age in descending order");
            System.out.println("enter 2 to see print who have high or low blood prssure");
            System.out.println("enter 3 to see detalis including the bill");
            System.out.println("enter 0 to exit");
            int w = input.nextInt();
            if(w==0)
            {
                break;
            } else if (w==1)
            {
                Collections.sort(patients);
                for (patient p:patients)
                {
                    System.out.println(p.toString());
                }
                System.out.println();
            } else if (w==2)
            {
                System.out.println("printing all the patients who have high or loww blood press");
                for (int i=0;i<patients.size();i++)
                {
                    if(patients.get(i).getDiastolic()<80||patients.get(i).getSystolic()>120)
                    {
                        System.out.println(patients.get(i).toString());
                    }
                }
                System.out.println();
            } else if (w==3)
            {
                System.out.println(" printing all petients and their bill");
                for (patient p:patients)
                {
                    if(p instanceof outdoorPatient)
                    {
                        p.printinfo();
                    }
                    if(p instanceof indoorpatient)
                    {
                        p.printinfo();
                    }
                }
            }


        }





    }
}
