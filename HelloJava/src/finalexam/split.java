package finalexam;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class split {
    public static void main(String[] args) {
        try {
            File f=new File("C:\\Users\\asmzo\\Desktop\\integers.txt");
            Scanner sc=new Scanner(f);
            while(sc.hasNext())
            {

                String x=sc.next();
                //System.out.println(x);
                String arry[]=x.split("-");
                if(arry[0].length()>=4||arry[1].length()>=4)
                {
                    System.out.println(arry[0]+"-"+arry[1]);
                }
            }
        }catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
