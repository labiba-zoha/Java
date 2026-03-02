package employee;

public class FulltimeEmployee extends Employee {
    private double monthySalary;


    @Override
    public String toString() {
        return super.toString()+"FulltimeEmployee{" +
                "monthySalary=" + monthySalary +
                '}';
    }

    public FulltimeEmployee(String name, String id, int day, int month, int year, double monthySalary) {
        super(name, id, day, month, year);
        this.monthySalary = monthySalary;
    }

    public void setMonthySalary(double monthySalary) {
        this.monthySalary = monthySalary;
    }
    public void setSalary( double Salary)
    {
     this.monthySalary=Salary;
    }

    @Override
    public double getsalary() {
        return monthySalary;
    }
    public void printinfo() {
        System.out.println("the full time employee");
        System.out.println(toString());
        System.out.println("the salary of the full time emplyee is "+this.getsalary());
    }
}
