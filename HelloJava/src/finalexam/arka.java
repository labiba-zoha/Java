package finalexam;

import java.util.ArrayList;
import java.util.Comparator;

public class arka {
    public static void main(String[] args) {

        ArrayList<Student> alist = new ArrayList<>();
        alist.add(new Student("Sonet", 15, 3.8));
        alist.add(new Student("Zhang", 17, 3.9));
        alist.add(new Student("Buffon", 20, 3.6));
        Student query = new Student("Zhang", 0, 0); // this should exist in alist
        // Task-(b): Properly call the contains method of the alist to find
        //whether the object query exists in it or not
        // Task-(c): Write the proper custom comparator and sort the alist using
        //sort method of the Collections class
        if(alist.contains(query))
        {
            System.out.println("exits");
        }
        else {
            System.out.println("donot exits");
        }








     alist.sort(new Comparator<Student>() {


         public int compare(Student s1,Student s2) {

         return (s1.age-s2.age)*-1;
         }
         });
        for(Student s:alist)
        {
            System.out.println(s.age);
        }

    }
}
class student1{
    public String name;
    public int age;
    public double cgpa;

    @Override
    public String toString() {
        return "student1{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", cgpa=" + cgpa +
                '}';
    }

    public student1(String name, int age, double cgpa) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
    }



    public boolean equals(student1 s) {
        if(s.name.equals(this.name))
        {
            return true;
        }
        else
        {
            return false;
        }

    }
}
