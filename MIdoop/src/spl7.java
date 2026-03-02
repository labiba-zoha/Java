import java.util.Scanner;

public class spl7 {
    public static void main(String[] args) {


        String name;
        String newname="";
        char ch;
        Scanner input = new Scanner(System.in);
        name=input.nextLine();
        for(int i=0;i<name.length();i++)
        {
             ch=name.charAt(i);

            if(ch>='A'&&ch<='Z')
            {
                newname=newname+(char)(ch+32);
            } else if ( ch>='a'&&ch<='z') {
                newname=newname+(char)(ch-32);

            }

        }
        System.out.println(newname);

    }
}
