import java.util.Calendar;

public class Account {
    private int id=0;
    private double balance=0.0;
    private double annualintersetrate=0.0;
    private Calendar datacreated;

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", balance=" + balance +
                ", annualintersetrate=" + annualintersetrate +
                ", datacreated=" + datacreated.getTime() +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAnnualintersetrate() {
        return annualintersetrate;
    }

    public void setAnnualintersetrate(double annualintersetrate) {
        this.annualintersetrate = annualintersetrate;
    }

    public Calendar getDatacreated() {
        return datacreated;
    }

    public Account(int id, double balance, double annualintersetrate) {
        this.id = id;
        this.balance = balance;
        this.annualintersetrate = annualintersetrate;
        datacreated=Calendar.getInstance();

    }


    public Account() {
    }
    public double getMonthyIntertRate()
    {
        return annualintersetrate/12;

    }
    public double getMonthyInterestamount()
    {
        return balance*(getMonthyInterestamount()/100);
    }
    public void withdraw(double amount)
    {
        if(amount>0&&this.balance-amount>=500)
        {
            balance=balance-amount;
            System.out.println("withdraw sucessful");
        }
        else {
            System.out.println("withdeaw unsucessful");
        }
    }
    public void despoit(double amout) {
        if (amout>0)
        {
            balance=balance+amout;
        }
    }
}
