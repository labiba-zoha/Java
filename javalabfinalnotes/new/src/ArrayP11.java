import java.util.Scanner;


public class ArrayP11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String str ;
        str=input.next();
        String[] words = str.split(" ");
        String max = words[0];
        for(String x: words){
            if(x.length() > max.length()){
                max = x;
            }
        }
        System.out.println(max);
    }
}

