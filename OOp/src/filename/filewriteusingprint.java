package filename;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class filewriteusingprint {
    public static void main(String[] args) {
        try {
            PrintWriter out=new PrintWriter("C:\\Users\\asmzo\\Desktop\\niama.txt");
           // for(int i=1;i<=10;i++) {
               // out.println("hello world");
           // }
            Scanner input=new Scanner(System.in);
            String name=input.next();
            int id=input.nextInt();
            double cgap=input.nextDouble();
            Student s=new Student(name,id,cgap);
            out.println(s.toString());

            out.close();
        }catch (IOException e)
        {
            System.out.println(e.getMessage());
            System.out.println("hi i am in ifle ");
        }
        catch (InputMismatchException e)
        {
            System.out.println(e.getMessage());
            System.out.println("hi iam input mismatch");
        }
    }
}
