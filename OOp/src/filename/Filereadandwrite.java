package filename;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Filereadandwrite {
    public static void main(String[] args) {
        try {
            FileReader f2=new FileReader("C:\\Users\\asmzo\\Desktop\\integers.txt");
            //System.out.println("succesful");
            BufferedReader bf2=new BufferedReader(f2);
            FileWriter filew=new FileWriter("C:\\Users\\asmzo\\Desktop\\sum.txt");
            BufferedWriter bw=new BufferedWriter(filew);

            String input=" ";
            while(true)
            {
                input=bf2.readLine();
                if(input==null)
                {
                    break;
                }
                //System.out.println(input);
                String[] str=input.split(" ");
                int number1=Integer.parseInt(str[0]);
                int number2=Integer.parseInt(str[1]);
                int sum=number2+number1;
                System.out.println(sum);
                bw.write(sum+" ");
            }
            bf2.close();
            bw.close();
            filew.close();

        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

}
}
