package problem1;

public class Manager extends Employee {
   public double FindSalary(double c) {
        double d = (getExperience() * getScore()) / c;
        double s = Math.pow(d, c);
        return s;
    }
}

