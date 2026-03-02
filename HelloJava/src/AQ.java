public class AQ {

    double mark;
    int id;
}
class MTest{
    public void test(AQ m1,AQ m2)
    {
        AQ temp=m1;
        m1=m2;
        m2=temp;
    }
    public void test2(AQ m1,AQ m2)
    {
        int tempid=m1.id;
        m1.id=m2.id;
        m2.id=tempid;
        double tempmark=m1.mark;
        m1.mark=m2.mark;
        m2.mark=tempmark;

    }

}
class tes{
    public static void main(String[] args) {
        MTest testobj=new MTest();
        AQ e1,e2;
        e1=new AQ();
        e2=new AQ();
        //AQ e1=new AQ();
       // AQ e2=new AQ();
        e1.id=10;
        e1.mark=70;
        e2.id=20;
        e2.mark=80;
        System.out.println(e1.id+" "+ e1.mark);
         testobj.test(e1,e2);
        System.out.println(e1.id+" "+e1.mark);
        testobj.test2(e1,e2);
        System.out.println(e1.id  +" "+e1.mark);
        //System.out.println(e1.id+e2.id);


    }
}


