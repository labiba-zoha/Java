package Hospital;

import java.time.Year;
import java.util.Calendar;

public class patient implements Comparable<patient>{
    private String name;
    private Calendar age;
    private double systolic;
    private double diastolic;
    private double diabetiespoint;


    @Override
    public String toString() {
        return "patient{" +
                "name='" + name + '\'' +
                ", age=" + age.getTime() +
                ", systolic=" + systolic +
                ", diastolic=" + diastolic +
                ", diabetiespoint=" + diabetiespoint +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }






    public double getSystolic() {
        return systolic;
    }

    public void setSystolic(double systolic) {
        this.systolic = systolic;
    }

    public double getDiastolic() {
        return diastolic;
    }

    public void setDiastolic(double diastolic) {
        this.diastolic = diastolic;
    }

    public double getDiabetiespoint() {
        return diabetiespoint;
    }

    public void setDiabetiespoint(double diabetiespoint) {
        this.diabetiespoint = diabetiespoint;
    }

    public patient(String name,double systolic, double diastolic, double diabetiespoint,int year,int month,int day) {
        this.name = name;


        this.systolic = systolic;
        this.diastolic = diastolic;
        this.diabetiespoint = diabetiespoint;
        age=Calendar.getInstance();
        age.set(Calendar.YEAR,year);
        age.set(Calendar.MONTH,month);
        age.set(Calendar.DAY_OF_MONTH,day);

    }
    public double getInvoice()
    {
        return 0;
    }

    @Override
    public int compareTo(patient o) {
        if(this.age.get(Calendar.YEAR)>o.age.get(Calendar.YEAR))
        {
            return -1;
        }
        else if (this.age.get(Calendar.YEAR)==o.age.get(Calendar.YEAR)) {
            if(this.age.get(Calendar.MONTH)>o.age.get(Calendar.MONTH))
            {
                return 1;
            }
            else if(this.age.get(Calendar.YEAR)==o.age.get(Calendar.YEAR))
             {
                return -(this.age.get(Calendar.DAY_OF_MONTH)-o.age.get(Calendar.DAY_OF_MONTH));

            }
            else {
                return -1;
            }

        }
        else {
            return 1;
        }

    }
    public void printinfo()
    {

        System.out.println(toString());
        System.out.println("and the  patients bill="+getInvoice());
    }
}
