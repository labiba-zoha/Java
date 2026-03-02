public class ConBNT {
    public static void main(String[] args) {
        ConBN r1=new ConBN("labiba",34.5678);
        System.out.println(r1.getName());
        System.out.println(r1.getBalance());
        ConBN r2=new ConBN("",0.0);
        System.out.println(r2.getBalance());
        System.out.println(r2.getName());

    }
}
