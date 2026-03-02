package finalexam;

public class account {
    public String name;
    public double balance;

    public account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    public void withdaw(double amount) throws Insufficentbalnce
    {
        if(amount>balance)
        {
            throw new Insufficentbalnce(balance,amount);
        }
        balance=balance-amount;
    }

    public static void main(String[] args) {
        account s=new account("labiba",200);
        try {

            s.withdaw(300);
        }catch (Insufficentbalnce e)
        {
            System.out.println(e.getMessage());
        }
    }
}
class Insufficentbalnce extends Exception{
    public Insufficentbalnce(double bance,double amount)
    {
        super("the current balnce"+bance+" is lower than the withdraw"+amount+" "+" amount");
    }
}