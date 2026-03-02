public class Main {
    public static void main(String[] args) {
        Account acc=new Account(1122,20000,4.5);
        acc.withdraw(2500);
        acc.despoit(3000);
        System.out.println(acc.toString());
    }
}