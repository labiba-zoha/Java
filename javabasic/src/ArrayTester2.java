import java.util.Random;

public class ArrayTester2 {


    public static void main(String[] args) {
        float f[]=new float[5];
        float[] just;
        Random rnd=new Random();
        for(int i=0;i<f.length;i++)
        {
            f[i]=rnd.nextFloat();

        }
        System.out.println("f[3]"+f[3]);
        just=f;
        for (int i=0;i<f.length;i++)
        {
            System.out.println(f[i]);
        }
        System.out.println();

        for (int i=0;i<just.length;i++)
        {
            System.out.println(just[i]);
        }
        just[3]=2.9F;
        System.out.println("f[3]="+f[3]);
        f=new float[10];
        System.out.println(f[3]);
        System.out.println(just[3]);
        System.out.println();
        for (int i=0;i<f.length;i++)
        {
            System.out.println(f[i]);
        }
        System.out.println();
        for (int i=0;i<just.length;i++)
        {
            System.out.println(just[i]);
        }




    }
}
