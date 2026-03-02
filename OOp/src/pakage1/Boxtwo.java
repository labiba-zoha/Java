package pakage1;

public class Boxtwo {
    private int x=15;
    public int y=10;
    protected int z=5;
    public void pubfuc()
    {
        System.out.println("in the public ");
      //  System.out.println(z);

    }

    private void prifunc()
    {
        System.out.println("in the private");
        System.out.println(x);
    }
    protected void profunc()
    {
        System.out.println("in the protected function");
    }
}
