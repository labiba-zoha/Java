import pakagetwo.Point;

public class FinalTester {
    public final int size=10;
    public final int []Class=new int[size];
    public final int No;

    public FinalTester(int av) {
        No=av;
    }
    public void aM(int input,final float fixed)
    {
        final int newF=123;
        final int also=input;
        Class[3]=input;
    }

    public static void main(String[] args) {
        FinalTester f1=new FinalTester(5);
        f1.aM(13,2.2f);
        System.out.println(f1.No);
        System.out.println(f1.Class[3]);
       //final Point p1=new Point(10,10);
        //p1.setX(20);
       // p1=new Point(20,20)
    }

    public void changefinal()
    {
       // this.size=12;//errormy size
       // this.size++;
    }
   /* public void Parameterfianal(final int x)
    {
        x++;//we cant cahnge it
    }*/

}
