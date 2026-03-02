package finalexam;

import java.io.*;
import java.util.Scanner;

public class summer22 {
    public static void main(String[] args) {
        try {
                  File f=new File("C:\\Users\\asmzo\\Desktop\\A.txt");
                  Scanner sc=new Scanner(f);
                  FileWriter fw=new FileWriter("C:\\Users\\asmzo\\Desktop\\sum.txt",true);
                BufferedWriter bw=new BufferedWriter(fw);
                  int count=0;
                  while(sc.hasNext())
                  {
                      String input=sc.nextLine();
                      count++;
                      bw.write(input);
                      bw.newLine();
                  }
            System.out.println(count);
                  bw.close();
                  fw.close();
                  sc.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
