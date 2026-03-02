package finalexam;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class line {
    public static void main(String[] args) {
        ArrayList<String>lines=new ArrayList<>();
        try {
            File f=new File("C:\\Users\\asmzo\\Desktop\\integers.txt");
            Scanner sc=new Scanner(f);
            FileWriter fw=new FileWriter("C:\\Users\\asmzo\\Desktop\\sum.txt");
            BufferedWriter bw=new BufferedWriter(fw);
            while (sc.hasNext())
            {
                   String s=sc.next();
                   lines.add(s);
            }

            Collections.reverse(lines);
            for(int i=0;i<lines.size();i++)
            {
                System.out.println(lines.get(i));
            }
            ArrayList<String>newlines=new ArrayList<>();

            for(int i=0;i<5;i++)
            {

                //System.out.println(lines.get(i));

                newlines.add(lines.get(i));
            }
            Collections.reverse(newlines);
            for(int i=0;i<newlines.size();i++)
            {
               // System.out.println(newlines.get(i));
                bw.write(newlines.get(i));
                bw.newLine();
            }
            bw.close();
            fw.close();
            sc.close();



        }catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
