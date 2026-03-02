package finalexam;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class filetest {
 public static    ArrayList<Integer>num=new ArrayList<>();
 //public static ArrayList<>
    public static int findmax()
    {
        int max=num.get(0);
        for(int i=0;i<num.size();i++)
        {
            if(num.get(i)>max)
            {
                max=num.get(i);
            }
        }
        return max;
    }
    public static void main(String[] args) {


        try {
            File f = new File("C:\\Users\\asmzo\\Desktop\\integers.txt");
            Scanner sc = new Scanner(f);
           // FileWriter fw = new FileWriter("C:\\Users\\asmzo\\Desktop\\odd.txt");
           // BufferedWriter bf = new BufferedWriter(fw);
            //FileWriter fq = new FileWriter("C:\\Users\\asmzo\\Desktop\\even.txt");
            //BufferedWriter bq = new BufferedWriter(fq);

            //int x=sc.nextInt();
            //int y=sc.nextInt();
            //int sum=x+y;
            //bf.write(sum+" ");

            while(sc.hasNext())
            {
                String input=sc.nextLine();
                String []parts=input.split("/");
                //double sum=Double.parseDouble(parts[0])+Double.parseDouble(parts[1])+Double.parseDouble(parts[2]);
                int x=Integer.parseInt(parts[0]);
                num.add(x);
                //bf.write(sum+" ");
               // bf.newLine();
            }
            System.out.println("the highest= "+findmax());







           // bf.close();
           // fw.close();
            //bq.close();
            //fq.close();
            sc.close();

        } catch (
                IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
