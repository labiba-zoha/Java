public class A {
    String name ="baba";

    void message() {
        System.out.println("welcome to parent class");
    }
}
    class B extends A{
        String name;
        public B(String a,String b)
        {
            super.name=a;
            name=b;
        }

        @Override
        void message() {
            //super.message();
            System.out.println("welcome to child class");
        }
        void display()
        {
            message();
            super.message();
            System.out.println(super.name);


        }


    }
    class inheritace{
        public static void main(String[] args) {
            B b=new B("liza","labiba");
            b.message();
            System.out.println(b.name);
            b.display();
            A a=new A();
            System.out.println( a.name);
            a.message();

        }
    }

