import java.util.Scanner;

public class stringspl3 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String name;
        name=input.nextLine();
        char ch;
        int vowel=0;
        for(int i=0;i<name.length();i++)
        {
            ch=name.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='U'||ch=='O')
            {
                vowel++;
            }

        }
        System.out.println(vowel);

    }
}
