package finalexam;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class hardfile {
    public static void main(String[] args) {
       // ArrayList<Integer>num=ArrayList<>Intege();
         try {
             File f = new File("C:\\Users\\asmzo\\Desktop\\integers.txt");
             Scanner sc = new Scanner(f);
             FileWriter fw = new FileWriter("C:\\Users\\asmzo\\Desktop\\odd.txt");
             BufferedWriter bf = new BufferedWriter(fw);
             int i=1;
             while (sc.hasNext())
             {    int sum=0;

                 int x=sc.nextInt();
                 int y=sc.nextInt();

                 sum=x+y;


                 bf.write( " the line"+i+" "+sum+" ");

                 bf.newLine();
                 i++;




             }
             bf.close();
             fw.close();
             sc.close();
         }catch (IOException e)
         {
             System.out.println(e.getMessage());
         }


    }
}
