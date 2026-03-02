package filename;

import java.io.BufferedReader;
import java.io.FileReader;

public class F2 {
    public static void main(String[] args) {
        try {
            FileReader f2=new FileReader("C:\\Users\\asmzo\\Desktop\\naba.txt");
            System.out.println("succesful");
            BufferedReader bf2=new BufferedReader(f2);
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
            }
            bf2.close();

        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
