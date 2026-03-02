import java.util.Scanner;

public class ArrayP5 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String name;
        name=input.next();
        String rev="";
        for(int i=0;i<name.length();i++)
        {
            char ch=name.charAt(i);
            rev=ch+rev;
        }
        if(name.equalsIgnoreCase(rev))
        {
            System.out.println(name+" is pandloim");
        }
        else
        {
            System.out.println(name+" is not  pandloim");
        }

    }
}
