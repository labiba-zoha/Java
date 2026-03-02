import java.util.Scanner;

public class duplicate {
    public static void main(String[] args) {


        String name;
        Scanner input = new Scanner(System.in);
        name = input.nextLine();
        String [] word=name.split(" ");//returns a string array
        String max=word[0];
        for(String s:word)
        {
            if(s.length()>max.length())
            {
                max=s;
            }
        }
        System.out.println(max);

    }
}
