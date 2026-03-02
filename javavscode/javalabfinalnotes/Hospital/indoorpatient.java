package Hospital;

import java.util.Calendar;

public class indoorpatient extends patient{
    private Calendar admissiondateoflife;
    private int bedno;
    private double dailyfee;


    @Override
    public String toString() {
        return super.toString()+"indoorpatient{" +
                "admissiondateoflife=" + admissiondateoflife.getTime() +
                ", bedno=" + bedno +
                ", dailyfee=" + dailyfee +
                '}';
    }

    public Calendar getAdmissiondateoflife() {
        return admissiondateoflife;
    }

    public void setAdmissiondateoflife(Calendar admissiondateoflife) {
        this.admissiondateoflife = admissiondateoflife;
    }

    public int getBedno() {
        return bedno;
    }

    public void setBedno(int bedno) {
        this.bedno = bedno;
    }

    public double getDailyfee() {
        return dailyfee;
    }

    public void setDailyfee(double dailyfee) {
        this.dailyfee = dailyfee;
    }

    public indoorpatient(String name, double systolic, double diastolic, double diabetiespoint, int year, int month, int day, int bedno, double dailyfee, int admisionyear, int admissinonmaont, int
            admiisondate) {
        super(name, systolic, diastolic, diabetiespoint, year, month, day);
        admissiondateoflife=Calendar.getInstance();
        admissiondateoflife.set(Calendar.YEAR,admisionyear);
        admissiondateoflife.set(Calendar.MONTH,admissinonmaont);
        admissiondateoflife.set(Calendar.DAY_OF_MONTH,admiisondate);

        //this.admissiondate = admissiondate;
        this.bedno = bedno;
        this.dailyfee = dailyfee;
    }
    public double getInvoice()
    {
        //int days=
        Calendar current=Calendar.getInstance();
        int days=current.get(Calendar.DAY_OF_MONTH)-admissiondateoflife.get(Calendar.DAY_OF_MONTH);
        return days*dailyfee;
    }
    public void printinfo()
    {
        System.out.println("indoor patient");
        System.out.println(toString());
        System.out.println("and the  patients bill="+getInvoice());
    }
}

