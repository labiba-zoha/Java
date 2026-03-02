package finalexam;

public class mythread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("hi");
        }
    }


    public static void main(String[] args) {
        mythread m=new mythread();
        m.start();

        for(int i=1;i<=10;i++)
        {
            System.out.println("goobye");
        }
        try {
            m.join();
        }catch (InterruptedException e)
        {
            System.out.println(e.getMessage());
        }

    }
}
