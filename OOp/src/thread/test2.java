package thread;

public class test2 {
    public static void main(String[] args) {
        child t=new child();
        System.out.println("main state"+Thread.currentThread().getState());
        System.out.println(t.getState());
        t.start();
        System.out.println(t.getState());
        System.out.println("main goes to seep");
        try {
            Thread.sleep(1000);
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("main wakes up");
        System.out.println(t.getState());
        System.out.println("main state"+Thread.currentThread().getState());
    }
}
class child extends Thread{
    public void run()
    {
        System.out.println("hello thred two");
    }
}
