package problem1;

public class Main {
    public static void main(String[] args) {
        Employee officer1 = new Officer();
        //u canot create object of abstract class
        Employee Manger1 = new Manager();
        officer1.setExperience(5);
        officer1.setScore(85);
        System.out.println(officer1.FindSalary(0.9));
        Manger1.setExperience(9);
        Manger1.setScore(68);
        System.out.println(Manger1.FindSalary(0.21));


    }
}
