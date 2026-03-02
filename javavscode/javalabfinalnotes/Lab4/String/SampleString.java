import java.util.ArrayList;
import java.util.Scanner;
public class SampleString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // str = str + " World";
        // System.out.println(str.charAt(str.length() -1));
        String str = "Welcome to Java Programming";
        String[] words = str.split(" ");
        String max = words[0];
        for(String word: words){
            if(word.length() > max.length()){
                max = word;
            }
        }
        System.out.println(max);
    }
}