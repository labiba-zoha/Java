public class tester {

    public static void Do(Base o)
    {
        o.print();
    }
    public static void main(String[] args) {
        Base x=new Base();
        Base y=new Derived();
        Derived z=new Derived();
        Do(x);
        Do(y);
        Do(z);
    }
}
