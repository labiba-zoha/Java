import java.util.Scanner;

public class Stringspl4 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String name;
        name=input.nextLine();
        char ch;
        int vowel=0;
        for(int i=0;i<name.length();i++)
        {
            ch=name.charAt(i);
            if(ch==' ')
            {
                vowel++;
            }

        }
        System.out.println(vowel+1);
        String newname=name.toUpperCase();
        System.out.println(newname);
    }
}
