package thread;

public class twothread {
    public static void main(String[] args) {
        //i am the main thread
        System.out.println(Thread.currentThread());
        System.out.println(Thread.currentThread().getState());
        mythread mtl=new mythread();
        System.out.println(mtl.getName());
        System.out.println(mtl.getState());//as the second thread is not running yet
        mtl.start();
        System.out.println("main ends here"+Thread.currentThread().getState());
        //first right man
        //if we want main to finsh after my thread
        try {
            mtl.join();
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
       }

        System.out.println("main state "+Thread.currentThread().getState());
    }
}
class mythread extends Thread{
    public void run()
    {
        System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().getState());
        try {
            Thread.sleep(2000);
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("After sleep "+Thread.currentThread().getName()+Thread.currentThread().getState());
    }
}
