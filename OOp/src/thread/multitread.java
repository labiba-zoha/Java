package thread;

public class multitread {
    public static void main(String[] args) {
        mythreadlife t1=new mythreadlife();
        myruubale r1=new myruubale();
        Thread t2=new Thread(r1);
        //t1.setDaemon(true);
        //t2.setDaemon(true);
        t1.start();
        //System.out.println(1/0);//only the main thear will give eroor other will run
        // as thsee three are user threa
        // if the two thread were demon thread then the jvvm
        //will stop the thread when the main thread or any user
        //therae is given error

        try {
            t1.join();

            //it means the main will start the t2 when t1 is dead
            //t1.join(3000);//it main the main will star t2 after 3 sends of t1 running
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t2.start();


    }
}
class mythreadlife extends Thread{
    public void run()
    {
       for(int i=10;i>0;i--)
       {
           System.out.println("the threa #1 :"+i);
           try {
               Thread.sleep(1000);
           }catch (Exception e)
           {
               System.out.println(e.getMessage());
           }
       }
        System.out.println("thread number-1 is finshed");
    }

}
class myruubale implements Runnable{
    public void run()
    {
        for(int i=0;i<10;i++)
        {
            //System.out.println(1/0);// this will thorw will error runnable will stop but extend will keep running
            System.out.println("the threa #2 :"+i);
            try {
                Thread.sleep(1000);
            }catch (Exception e)
            {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("thread-2 number is finshed");
    }
    }




