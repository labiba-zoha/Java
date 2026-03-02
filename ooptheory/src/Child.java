public class Child extends parent {
    String subject="english";

}
 class Grandchild extends Child{
    int marks=80;
}
 class tester{
    public static void main(String[] args) {
        Grandchild g=new Grandchild();
        System.out.println( g.marks);
        System.out.println(g.name);
        System.out.println(g.subject);
        System.out.println(g.age);
        Child c=new Child();
        System.out.println(c.subject);
        System.out.println(c.name);
        System.out.println(c.age);

    }

}