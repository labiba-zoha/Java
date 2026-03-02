package employee;

import java.util.Calendar;

public class Employee implements Comparable<Employee>{
   private String name;
  private   String id;
   private Calendar dateofbirth;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Calendar getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(Calendar dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public void getyear()
    {

    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                ", dateofbirth=" + dateofbirth.getTime() +
                '}';
    }

    public Employee(String name, String id, int day, int month, int year) {
        this.name = name;
        this.id = id;
        dateofbirth=Calendar.getInstance();
        dateofbirth.set(Calendar.DAY_OF_MONTH,day);
        dateofbirth.set(Calendar.MONTH,month);
        dateofbirth.set(Calendar.YEAR,year);
    }
    public double getsalary()
    {
        return 0;
    }
    public void printinfo()
    {
        System.out.println(toString());
        System.out.println(" the salary= "+getsalary());
    }

    @Override
    public int compareTo(Employee o) {

        if(this.getsalary()>o.getsalary())
        {
            return 1;
        }
        else if(this.getsalary()==o.getsalary())
        {


            return 0;      //sorted based on name alphately order
        }
        else {
            return -1;
        }
    }
}
