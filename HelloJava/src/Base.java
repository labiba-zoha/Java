public class Base {
    public void print() {
        System.out.println("base");
    }
}

    class Derived extends Base {
        @Override
        public void print() {
            System.out.println("derived");
        }
    }

