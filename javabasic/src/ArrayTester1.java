import java.util.Random;

public class ArrayTester1 {
    public static void main(String[] args) {
        int a[];
        a=new int[10];
        Random rnd=new Random();
        for(int i=0;i<a.length;i++)
        {
            a[i]=rnd.nextInt(a.length);
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]+" ");
        }
        System.out.println();
        a=new int[10];
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
        System.out.println();

    }
}
