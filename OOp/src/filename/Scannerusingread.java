package filename;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Scannerusingread {

    public static void main(String[] args) {
        ArrayList<Student>students=new ArrayList<>();
        try {
            File f=new File("C:\\Users\\asmzo\\Desktop\\labiba.txt");
            Scanner sc=new Scanner(f);
            while (sc.hasNext())
            {
                String name=sc.next();
                int id=sc.nextInt();
                double cgpa=sc.nextDouble();
                Student s=new Student(name,id,cgpa);
                students.add(s);

            }
           for(Student s1:students)
           {
               System.out.println(s1.toString());
           }

            sc.close();
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
