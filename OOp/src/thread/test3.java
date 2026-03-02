package thread;

public class test3 {
    public static void main(String[] args) {
        System.out.println(" the main sate"+Thread.currentThread().getState());
        childs c=new childs();
        Thread t=new Thread(c);
        System.out.println(t.getState());
        t.start();
        System.out.println(t.getState());
        System.out.println("main goes to sleep");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("main wakes up");
        System.out.println(t.getState());
        System.out.println("main state"+Thread.currentThread().getState());
    }
}
class childs implements Runnable{
    @Override
    public void run() {
        System.out.println("hello runnable");
    }
}
