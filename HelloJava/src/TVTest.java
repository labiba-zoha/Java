public class TVTest {
    public static void main(String[] args) {
        Tv ra=new Tv(1,"sum",4000);
        Tv rb=new Tv(2,"sony",3800);
        Tv rc;
        rc=rb;
         rb=new Tv(5,"wal",3000);
         rc=ra;
         ra=new Tv(2,"lg",4200);

         rb.upadte(rc.market);
        System.out.println(ra.id +" "+rb.id+" "+ rc.id);
    }
}
