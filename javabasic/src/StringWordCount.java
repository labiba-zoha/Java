import java.util.StringTokenizer;

public class StringWordCount {
    public static void Wordcount(String a)
    {
        StringTokenizer tk=new StringTokenizer(a);
        System.out.println(tk.countTokens());
    }
    public static void func(String b)
    {
        String[] Strarray=b.split(" ");
        System.out.println(Strarray.length);
    }
    public static void main(String[] args) {
        Wordcount("Hello WOrld i Love u");
        func("lbiba binte zoha");


    }

}
