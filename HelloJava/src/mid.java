public class mid {
    int x = 10;

    {
        x = 20;
        System.out.println("@Block=" + x);
    }

    mid(int x1, int x2) {
        x = x1 + x2;
        System.out.println("@Constructor-2=" + x);
    }

    mid(int x1) {
        this(100, 200);
        x = x1;
        System.out.println("@Constructor-1=" + x);
    }

    mid() {
        this(50);
        x = 30;
        System.out.println("@Constructor-0=" + x);

    }
}
class InitBlock {
    public static void main(String[] args) {
        mid obj1 = new mid(30);
        System.out.println("@End=" + obj1.x);
    }
}
