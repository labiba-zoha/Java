import java.util.StringTokenizer;

public class StringTester {
    public static void main(String[] args) {
        String str="Bangladesh";
        System.out.println(str);
        str = str+" Wins the match";
        System.out.println(str);
        String newstr=str;
        System.out.println(newstr);
        newstr=newstr+" against WI";
        System.out.println(str);
        System.out.println(newstr);
        StringTokenizer tker=new StringTokenizer(newstr);
        System.out.println(tker.nextToken());
        System.out.println(tker.nextToken());
        while (tker.hasMoreTokens())
        {
            System.out.println(tker.nextToken());
        }
        System.out.println(newstr.toUpperCase());
        System.out.println(newstr);
        String[] myArray=newstr.split(" ");
        for (int i=0;i<myArray.length;i++)
        {
            System.out.println(i+ " "+myArray[i]);
        }

    }
}
