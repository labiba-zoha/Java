public class threeRectangleTester {
    public static void main(String[] args) {
        Rectangle1 r1 = new Rectangle1();
        r1.height = 5;
        r1.width = 6;
        Rectangle1 r2 = new Rectangle1();
        r2.height = 8;
        r2.width = 4;
        if (r1.getArea() > r2.getArea()) {
            System.out.println("r1 does  have  a larger area");
        } else {
            System.out.println("r1 doest not have alarger area");
        }
        r1.Width(2);
        if (r1.getArea() > r2.getArea()) {
            System.out.println("r1 does  have  a larger area");
        } else {
            System.out.println("r1 doest not have alarger area");
        }

    }
}
