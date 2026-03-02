package filename;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class filewrite {
    public static void main(String[] args) {
        try {

            FileWriter f = new FileWriter("C:\\Users\\asmzo\\Desktop\\output.txt");
            BufferedWriter bw=new BufferedWriter(f);
            bw.write("hello world");
            bw.close();
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

}
