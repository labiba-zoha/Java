import java.util.Random;

public class inziationBlock {
    private String name;
    private double balance;
    public int id;
    {
        name="labiba";
        balance=13.45;
        id=new Random().nextInt(999);

    }

    public String getName() {
        return name;
    }
    public double getBalance(){
        return balance;

    }

    public void setName(String s) {
        name = s;
    }

    public void setBalance(double b) {

        balance = b;
    }
}
