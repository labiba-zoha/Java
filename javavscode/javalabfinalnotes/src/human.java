 class human {
    public void whoAmI(){
        System.out.println("I am human");
    }

}
class Student extends human{
    public void whoAmI(){
        System.out.println("I am student");
    }
}
class GradStudent extends Student {
    public void whoAmI() {
        System.out.println("I am graduate student");
    }
}
     class test{
    public static void testFnc(human h){
        h.whoAmI();
    }
    public static void main(String[] args) {
        testFnc(new human());
        testFnc(new Student());
        testFnc(new GradStudent());
        human h = new GradStudent();;
        h.whoAmI();
        Student s = (Student)h;
        s.whoAmI();
        GradStudent gs = (GradStudent)s;
        gs.whoAmI();
    }
}


