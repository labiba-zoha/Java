class OuterDemo {

    static int a = 100;
    String s1 = "Programming";
    String s2 = "Java";
    static double b = 15.5;

    public static void main(String[] args) {
        OuterDemo outer = new OuterDemo();
        System.out.println(outer.s2 + a + b + outer.s1);
    }

    OuterDemo() {
        Inner1 inner1 = new Inner1();
        Inner2 inner2 = new Inner2();
        System.out.println(inner1.s1);
    }

    class Inner1 {

        int a = 30;
        String s1 = "Object-Oriented";
        String s2 = "100";
        double b = 15.5;

        Inner1() {
            System.out.println(OuterDemo.this.s1 + s2);
            System.out.println(this.s1 + s2);
            System.out.println(OuterDemo.a * b);
        }
    }

    class Inner2 {

        String s1 = "Language";
        String s2 = "Python";

        Inner2() {

            System.out.println(this.s1+"-"+s2 + b);
        }
    }
}
