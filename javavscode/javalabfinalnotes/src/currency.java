 public class currency {
    public String country;
    public double amount = 2000.0;
    public boolean is;

    public currency() {
    }

    public currency(boolean is) {
        this.is = is;
    }

    public currency(double amount) {
        this.amount = amount;
    }

    public void addval(double c) {
        amount += c;
    }

    public double getAmount() {
        return amount;
    }

    public void addmount(double c, double amount) {
        amount =amount+c;
    }

}

