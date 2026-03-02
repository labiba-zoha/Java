 class base {
    public base() {
        System.out.println("base called");
    }
    public void show()
    {
        System.out.println("base show( )called");
    }
}
class Derived extends base {
    public Derived() {
        System.out.println("derived called");
    }

    @Override
    public void show() {
        System.out.println("derived show() called");
    }
}
 class test1 {

    public static void main(String[] args) {
        base b=new Derived();
        b.show();

    }
}