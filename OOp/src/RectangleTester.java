public class RectangleTester {
    public static void main(String[] args) {
       Rectangle rec1=new Rectangle();//object create rec1
        rec1.width=12;
        rec1.height=6;
        Rectangle rec2=new Rectangle();
        rec2.width=12;
        rec2.height=6;

        System.out.println(rec1.height);
        System.out.println(rec1.width);
        System.out.println(rec1.getArea());
        System.out.println(rec2.getArea());
        rec1.increaseWidth();
        System.out.println(rec1.getArea());
        System.out.println(rec2.getArea());


    }
}
