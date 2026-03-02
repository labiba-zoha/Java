public class subclassTester {
    public static void main(String[] args) {




        person p2=new Student();
        Student s2=(Student) p2;//then p2 parent can acess student
        s2.display();
        System.out.println(((Student) p2).marks);
        person p1=new person();
        Student s1= new Student();
        s1=(Student) p1;//error as p1 is refering to the parent object runtime error.


    }
}
