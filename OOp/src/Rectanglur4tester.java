public class Rectanglur4tester {
    public static void main(String[] args) {
        Rectangle4 rec1=new Rectangle4();
        System.out.println("in inside the main");
        System.out.println(rec1.getHeight());
        System.out.println(rec1.getWidth());
        Rectangle4 r2=new Rectangle4(rec1);
        {
            System.out.println("new object");
            System.out.println(r2.getWidth());
            System.out.println(r2.getHeight());
        }
    }
}
