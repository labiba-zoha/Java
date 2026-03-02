public class CheckingAccout  extends Account{
    private double overdraftLimit;

    @Override
    public String toString() {
        return "CheckingAccout{" +super.toString()+
                "overdraftLimit=" + overdraftLimit+
                '}';
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public CheckingAccout(int id, double balance, double annualintersetrate, double overdraftLimit) {
        super(id, balance, annualintersetrate);
        this.overdraftLimit = overdraftLimit;
    }
}
