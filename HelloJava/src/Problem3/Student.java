package Problem3;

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

    // Task-(a): Override the equals method that returns true if names of two students are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return name.equals(student.name);
    }

    public Student find() {
        if (this.name.equals("Sonet")) {
            return this;
        } else {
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
        alist.add(new Student("peter",23,4.5));

        // Task-(b): Properly call the contains method of the alist to find
        // whether the object query exists in it or not
        Student query = new Student("Buffon", 20, 3.6);
        Student temp=null;
        for(Student s:alist)
        {
            if(s.name.equals("peter"))
            {
                temp=s;
                break;
            }
        }
        if (alist.contains(temp))
        {
            System.out.println("true");
        }
        else {
            System.out.println("no");
        }

        // Task-(c): Write the proper custom comparator and sort the alist using
        // sort method of the Collections class

        Collections.sort(alist, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s2.age, s1.age); // Sorting in descending order by age
            }
        });

        for (Student s : alist) {
            System.out.println(s.age);
        }
    }
}

