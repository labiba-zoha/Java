package finalexam;

public class Creditcard {
    private double credit_limit;
    private double credit_current;

    public Creditcard(double limit) throws InvalidTxnException {
        if (limit < 0) {
            throw new InvalidTxnException(limit + " is not valid amount");
        }
        credit_limit = limit;
        credit_current = 0;
    }

    public void withdraw(double amount) throws InvalidTxnException {
        if (amount < 0) {
            throw new InvalidTxnException(amount + " is not valid amount");
        } else if (amount > credit_limit) {

            throw new InvalidTxnException(amount + " is not valid amount");
        }
        credit_limit -= amount;
    }



    public static void main(String[] args) {
        Creditcard c1;
        Creditcard c2;
        try {

           c1 =new Creditcard(-5000);


        }catch (InvalidTxnException e)
        {
            System.out.println(e.getMessage());
        }
        try {
            c2 =new Creditcard(10000);



            c2.withdraw(7000);
            c2.withdraw(4000);
        }catch (InvalidTxnException e)
        {
            System.out.println(e.getMessage());
        }







    }

}
class InvalidTxnException extends Exception{
    public InvalidTxnException(String str)
    {
        super(str);
    }
}
