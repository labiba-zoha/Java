package employee;

public class ParttimeEmployee extends Employee{
    private double hour;
    private double hourlyrate;


    @Override
    public String toString() {
        return super.toString()+"ParttimeEmployee{" +
                "hour=" + hour +
                ", hourlyrate=" + hourlyrate +
                '}';
    }

    public ParttimeEmployee(String name, String id, int day, int month, int year, double hour, double hourlyrate) {
        super(name, id, day, month, year);
        this.hour = hour;
        this.hourlyrate = hourlyrate;
    }

    public double getHour() {
        return hour;
    }

    public void setHour(double hour) {
        this.hour = hour;
    }

    public double getHourlyrate() {
        return hourlyrate;
    }

    public void setHourlyrate(double hourlyrate) {
        this.hourlyrate = hourlyrate;
    }

    @Override
    public double getsalary() {

        double salary=hour*hourlyrate;
        if(salary<200)
        {
            return 200;
        }
        else {
            return salary;
        }

    }


    @Override
    public void printinfo() {
        System.out.println("part timr");
        System.out.println(toString());
        System.out.println("the part time employee slary is"+this.getsalary());
    }
}
