public class TwoRectangleTester {
    public static void main(String[] args) {


        Rectangle r1 = new Rectangle();
        r1.height = 5;
        r1.width = 6;
        Rectangle r2 = new Rectangle();
        r2.height = 8;
        r2.width = 4;
        if (r1.getArea() > r2.getArea()) {
            System.out.println("r1 does  have  a larger area");
        } else {
            System.out.println("r1 doest not have alarger area");
        }

    }
}
