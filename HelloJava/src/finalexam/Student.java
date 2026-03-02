package finalexam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Student {


    public String name;
    public int age;
    public double cgpa;

    public Student(String name, int age, double cgpa) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
    }

    // Task-(a): Override the equals method that returns true if name of two
    //students are equal
   // @Override
    public boolean equals(Student s) {
        if (this.name.equals(s.name)) {
            return true;
        }
        else {
            return false;
        }
    }
    public Student find()
    {
        if(this.name.equals("sonet")){
            return this;
        }
        else
        {
            return null;
        }
    }
}
     class ArrayListDemo {
        public static void main(String[] args) {

            ArrayList<Student> alist = new ArrayList<>();
            alist.add(new Student("Sonet", 15, 3.8));
            alist.add(new Student("Zhang", 17, 3.9));
            alist.add(new Student("Buffon", 20, 3.6));
           // Student query = new Student("Zhang", 0, 0); // this should exist in alist
            // Task-(b): Properly call the contains method of the alist to find
            //whether the object query exists in it or not
            // Task-(c): Write the proper custom comparator and sort the alist using
            //sort method of the Collections class

            if(alist.contains(new Student("Buffon", 20, 3.6).find()))
            {
                System.out.println("true");
            }




           // Collections.sort(alist, new Comparator<Student>() {
               // @Override



               // public int compare(Student s1,Student s2) {

                   // return (s1.age-s2.age)*-1;
               // }
           // });
            for(Student s:alist)
            {
                System.out.println(s.age);
            }

        }
    }


