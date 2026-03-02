package filename;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.Buffer;

public class filereader {
    public static void main(String[] args) {

        try {
            FileReader fread = new FileReader("C:\\Users\\asmzo\\Desktop\\naba.txt");
            System.out.println("sucecfully oped");
            BufferedReader bref=new BufferedReader(fread);
             String input=" ";
             while (true) {

               input=bref.readLine();
               if(input==null)
               {
                   break;
               }
                 System.out.println(input.toUpperCase());
             }
             bref.close();
        }

        catch (FileNotFoundException e)
        {
            System.out.println(e.getMessage());
        }
        catch (IOException e)
        {
            System.out.println("exception");
            System.out.println(e.getMessage());
        }

    }
}
