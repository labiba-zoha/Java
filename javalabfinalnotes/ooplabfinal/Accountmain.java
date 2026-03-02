import java.util.ArrayList;
import java.util.Scanner;

public class Accountmain {
    public static ArrayList<Account> myaccounts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("enter 1 to create ckecking account ");
            System.out.println("enter 2 to create saving account");
            System.out.println("enter 0 to exit");
            int x = input.nextInt();
            if (x == 0) {
                break;
            } else if (x == 1) {
                System.out.println("enter id");
                int id = input.nextInt();
                System.out.println("enter the balnce");
                double balnce = input.nextDouble();
                System.out.println("entr the annula interst rate");
                double interstanual = input.nextDouble();
                System.out.println("enter the overdraft");
                double over = input.nextDouble();
                checkingaccount ck = new checkingaccount(id, balnce, interstanual, over);
                myaccounts.add(ck);

            } else if (x == 2) {

                System.out.println("enter id");
                int id = input.nextInt();
                System.out.println("enter the balnce");
                double balnce = input.nextDouble();
                System.out.println("entr the annula interst rate");
                double interstanual = input.nextDouble();

                String cride = input.next();
                if (cride.length() > 16) {
                    System.out.println("enter agian");
                } else {
                    SavingAccount sv = new SavingAccount(id, balnce, interstanual, cride);
                    myaccounts.add(sv);
                }

            }
        }
        for (Account m : myaccounts) {
            System.out.println(m.toString());
            System.out.println("intialy");
        }
        for (Account m : myaccounts) {
            if (m instanceof checkingaccount) {
                m.withdraw(500);
            } else if (m instanceof SavingAccount) {
                m.withdraw(100);
            }
            System.out.println("after withdraw");
            System.out.println(m.toString());
        }
        for (Account m : myaccounts) {
            if (m instanceof checkingaccount) {
                m.deposit(500);
            } else if (m instanceof SavingAccount) {
                m.deposit(100);
            }
            System.out.println("after deposit");
            System.out.println(m.toString());

        }
        for (Account m : myaccounts) {
            if (m instanceof SavingAccount) {
                System.out.println(m.getCreditcarebalance());
            }

        }
    }
}

