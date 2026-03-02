package expection;

public class mylife {


        public static void main(String args[]) {
            int d, a;
            try { // monitor a block of code.
                d = 0;
                a = 42 / d;
                System.out.println("This will not be printed.");
            } catch (ArithmeticException e) { // catch divide-by-zero error
                System.out.println("Exception Message: "+e.getMessage());
                System.out.println("Division by zero.");
            }

            finally
            {
                System.out.println("hi am finall");
            }
            System.out.println("After catch statement.");
        }
    }


