package thread;

public class implent {
    public static void main(String[] args) {
        //i am main


        System.out.println(Thread.currentThread().getState());
        System.out.println("i am main start");
        MyThrea ml2=new MyThrea();
       Thread t=new Thread(ml2);
        System.out.println(t.getState());
       t.start();
        System.out.println(t.getName());
        System.out.println(t.getState());
        System.out.println(" i am main endin");


    }
}
class MyThrea implements Runnable{
    //static final  int a=0;
    //we cannot write in interfe claas
    //like print we can only implemt the method and
    //write in it
    //

    public void run()
    {


        System.out.println(Thread.currentThread().getState()+" "+Thread.currentThread().getName());
        try {
            Thread.sleep(50);
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("after sleep i am in thread 2 of implent class");
    }
}
