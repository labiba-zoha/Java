package thread;

public class singlethread {
    public static void main(String[] args) {
        System.out.println("first step");
        System.out.println(Thread.currentThread());
        Thread.currentThread().setName("simple");
        System.out.println(Thread.currentThread()+" "+Thread.currentThread().getState());
        System.out.println();

        try {
            for(int i=0;i<5;i++)
            {
               Thread.sleep(2000);
                System.out.println("in sleep"+i);
            }
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("second sate");
        System.out.println(Thread.currentThread().getState());
    }
}
