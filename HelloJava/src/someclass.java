public class someclass {

        someclass(){
            System.out.println("I am the base constructor");
        }
        someclass(int a){
            this();
            System.out.println("I have an extra value: "+ a);
            this.someMethod(a);
        }
        someclass(int a, double b){
            this(a);
            System.out.println("I have more values: " + b);
        }
        public void someMethod(){
            System.out.println("I have no param");
        }
        public void someMethod(int c){
            System.out.println("I borrow "+c+" form a constructor");
        }

    }
class u {
    public static void main(String[] args) {
        someclass s = new someclass(5,6.3);
        s.someMethod();
        boolean flag=false;
        if(flag)
        {
            System.out.println("true");
        }
    }
}
