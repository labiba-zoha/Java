import java.util.Calendar;

public class SavingAcoocut extends Account{
    private String creditno;
    private Calendar expiryDate;

    public SavingAcoocut(int id, double balance, double annualintersetrate, String creditno) {
        super(id, balance, annualintersetrate);
        this.creditno = creditno;
        Calendar exp=Calendar.getInstance();
       // exp.set();
    }


}
