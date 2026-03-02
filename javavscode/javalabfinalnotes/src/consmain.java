public class consmain {
    public static void main(String[] args) {
        currency x=new currency();
        currency y=new currency(1000.0);
        currency z=new currency(true);
        x.addval(5000.0);
        y.amount+=2000.0;
       // System.out.println(z.getAmount());
        z.addmount(3000.0,1000.0);
        System.out.println(x.getAmount()+""+x.is);
        System.out.println(y.getAmount()+""+y.is);
        System.out.println(z.amount+""+z.is);

    }
}
