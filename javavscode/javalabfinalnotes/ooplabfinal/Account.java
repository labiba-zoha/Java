import java.util.Calendar;

public class Account {
    private int id=0;
    private double balance=0.0;

    private double annulaInterestRate=0.0;
    private Calendar datacreated;

    public Account(int id, double balance, double annulaInterestRate) {
        this.id = id;
        this.balance = balance;
        this.annulaInterestRate = annulaInterestRate;
        this.datacreated=Calendar.getInstance();
    }

    public Account() {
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

    public double getAnnulaInterestRate() {
        return annulaInterestRate;
    }

    public void setAnnulaInterestRate(double annulaInterestRate) {
        this.annulaInterestRate = annulaInterestRate;
    }

    public Calendar getDatacreated() {
        return datacreated;
    }

    public void setDatacreated(Calendar datacreated) {
        this.datacreated = datacreated;
    }
    public double getMonthlyInterestRate()
    {
        return  annulaInterestRate/12;
    }
    public  double getMonthyInterestAmount()
    {
        return  balance*getMonthlyInterestRate()/100;
    }
    public void withdraw(double amount)
    {
        if(balance-amount>=500&&amount>0)
        {
            balance=balance-amount;
            System.out.println("withdraw suceeful");
        }
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", balance=" + balance +
                ", annulaInterestRate=" + annulaInterestRate +
                ", datacreated=" + datacreated.getTime() +
                '}';
    }

    public void deposit(double amount)
    {
        if(amount>0)
        {
            balance=balance+amount;
            System.out.println("deposit succesful");
        }
    }

    public double getOverdraftlimit() {
        return 0;
    }
    public double getCreditcarebalance()
    {
              return 0;
    }
    }
