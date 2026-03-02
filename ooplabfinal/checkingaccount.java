import java.util.Calendar;

public class checkingaccount extends Account {
    private double overdraftlimit;

    public checkingaccount(int id, double balance, double annulaInterestRate, double overdraftlimit) {
        super(id, balance, annulaInterestRate);
        this.overdraftlimit = overdraftlimit;
    }

    public double getOverdraftlimit() {
        return overdraftlimit;
    }

    public void setOverdraftlimit(double overdraftlimit) {
        this.overdraftlimit = overdraftlimit;
    }

    @Override
    public void withdraw(double amount) {
        if(getBalance()-amount>=-overdraftlimit&&amount>0)
        {

            setBalance(getBalance()-amount);
            System.out.println("withdraw succeful");
        }

    }

    @Override
    public String toString() {

        return super.toString()+"checkingaccount{" +
                "overdraftlimit=" + overdraftlimit +
                '}';
    }
}
