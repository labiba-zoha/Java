package filename;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class buffer {
    public static void main(String[] args) {
        ArrayList<Student>students=new ArrayList<>();
        try {

            FileReader fr = new FileReader("C:\\Users\\asmzo\\Desktop\\labiba.txt");
            BufferedReader bre=new BufferedReader(fr);
            String input=" ";


            while (true)
            {

              input=bre.readLine();
              if(input==null)
              {
                  break;
              }
              String []parts=input.split(" ");
              String name=parts[0];
              int id=Integer.parseInt(parts[1]);

              double cgpa=Double.parseDouble(parts[2]);
              Student s=new Student(name,id,cgpa);
              students.add(s);


            }
            bre.close();
            for(Student s1:students)
            {
                System.out.println(s1.toString());
            }

        }catch (IOException e)
        {
            System.out.println(e.getMessage());
        }



    }
}
