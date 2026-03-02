public class MyclassTester {
    public static void main(String[] args) {
        Myclass c1=new Myclass();
        c1.name="labiba";
        c1.id=14;
        c1.balance=100;
        System.out.println(c1.f3(100));
        System.out.println(c1.name);
        System.out.println(c1.id);


        Myclass c2=new Myclass();//new object refer
        c2.name="niama";
        c2.id=28;
        c2.balance=1500;
        System.out.println(c2.name);
        System.out.println(c2.id);
        System.out.println(c2.f3(1000));

    }
}
