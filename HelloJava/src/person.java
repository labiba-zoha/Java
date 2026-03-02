public class person {
    private String name;
    private int age;
    private address A;
    person()
    {
        name="labiba";
        age=5;
        A=new address();
        A.city="dhaka";
        A.post=1200;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public address getA() {
        return A;
    }

    public void setA(address a) {
        A = a;
    }
}
class student extends person{
    public void print()
    {
        System.out.println(getName());
        System.out.println(getAge());
        System.out.println(getA().city+"and"+getA().post);
    }
}
class studentamin {

    public static void main(String[] args) {
        student s1=new student();
        s1.print();

    }
}

