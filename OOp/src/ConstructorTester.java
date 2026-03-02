public class ConstructorTester {
    public static void main(String[] args) {
        Constructor r1=new Constructor(5,6);
        System.out.println(r1.getHeight());
        System.out.println(r1.getWidth());
        Constructor r2=new Constructor();
        System.out.println(r2.getHeight());
        System.out.println(r2.getWidth());
        Constructor r3=new Constructor(0,0);
        //System.out.println(r3.getHeight());
       // System.out.println(r3.getWidth());
    }
}
