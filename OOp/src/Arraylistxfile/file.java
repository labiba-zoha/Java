package Arraylistxfile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class file {
    public static void main(String[] args) {
        ArrayList<student>students=new ArrayList<>();
        try{
            Scanner sc=new Scanner(new File("C:\\Users\\asmzo\\Desktop\\A.txt"));
            while(sc.hasNext())
            {
                String name=sc.next();
                int id=sc.nextInt();
                double cgpa=sc.nextDouble();//read file
                student s=new student(name,id,cgpa);
                students.add(s);
            }
            students.sort(new Comparator<student>() {
                @Override
                public int compare(student o1, student o2) {
                   // if(o1.id<o2.id)
                    //{
                      //  return -1;//ascding ordr
                    //}
                    //else if (o1.id== o2.id) {
                      //  return 0;
                    //}
                    //else {
                      //  return 1;
                    //}
                   // return o1.name.compareTo(o2.name);//sort by ascending
                   // return o1.name.compareTo(o2.name)*-1;//decsing ordersort
                     if(o1.id<o2.id)
                    {
                     return 1;//desascding ordr
                    }
                    else if (o1.id== o2.id) {
                      return 0;
                    }
                    else {
                      return -1;
                    }

                }
            });
            for (student s1:students)
            {
                System.out.println(s1.toString());
            }
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }

    }
}
class student{
    public String name;
    public int id;
    public double cgpa;

    @Override
    public String toString() {
        return "student{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", cgpa=" + cgpa +
                '}';
    }

    public student(String name, int id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }
}
