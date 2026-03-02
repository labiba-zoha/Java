public class ParentCon {
    String name;
    ParentCon()
    {
        System.out.println("inside parent ");
    }
}
class ChildCon extends ParentCon{
    ChildCon()
    {
        System.out.println("welcome to child class");
    }
}
class GradCon extends ChildCon{
    GradCon()
    {
        System.out.println("welcome to grand class");
    }
}
class Con{
    public static void main(String[] args) {
        GradCon g=new GradCon();
        ChildCon c=new ChildCon();
    }
}
