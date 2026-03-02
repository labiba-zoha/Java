package finalexam;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class number {
    public static void main(String[] args) {
        try {
            File f=new File("C:\\Users\\asmzo\\Desktop\\integers.txt");
            Scanner sc=new Scanner(f);
            FileWriter fw=new FileWriter("C:\\Users\\asmzo\\Desktop\\odd.txt");
            BufferedWriter bf=new BufferedWriter(fw);
            FileWriter fq=new FileWriter("C:\\Users\\asmzo\\Desktop\\even.txt");
            BufferedWriter bq=new BufferedWriter(fq);
            while(sc.hasNext())
            {
                String s=sc.next();
                int x=Integer.parseInt(s);
                if(x%2==0)
                {
                    bq.write(s+" ");
                    bq.newLine();
                } else if(x%2!=0)


                {
                    bf.write(s+" ");
                    bf.newLine();
                }
            }
            bf.close();
            fw.close();
            bq.close();
            fq.close();
            sc.close();

        }catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
