import java.util.Calendar;

public class SavingAccount extends Account{
    public String creidcardno;
    public Calendar expirydate;

    public SavingAccount(int id, double balance, double annulaInterestRate, String cred) {
        super(id, balance, annulaInterestRate);
        this.creidcardno=cred;
        expirydate=Calendar.getInstance();
        expirydate.set(Calendar.YEAR,getDatacreated().get(Calendar.YEAR)+4);
    }

    @Override
    public String toString() {
        return super.toString()+"SavingAccount{" +
                "creidcardno='" + creidcardno + '\'' +
                ", expirydate=" + expirydate .getTime()+
                '}';
    }

    public String getCreidcardno() {
        return creidcardno;
    }

    public void setCreidcardno(String creidcardno) {
        this.creidcardno = creidcardno;
    }

    public Calendar getExpirydate() {
        return expirydate;
    }

    public void setExpirydate(Calendar expirydate) {
        this.expirydate = expirydate;
    }
    public double getCreditcarebalance()
    {
            return super.getBalance()*3;
    }
}
