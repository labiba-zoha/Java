package Hospital;

public class outdoorPatient extends patient{
    private String speciality;
    private double consultationfee;

    @Override
    public String toString() {
        return super.toString()+"outdoorPatient{" +
                "speciality='" + speciality + '\'' +
                ", consultationfee=" + consultationfee +
                '}';
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public double getConsultationfee() {
        return consultationfee;
    }

    public void setConsultationfee(double consultationfee) {
        this.consultationfee = consultationfee;
    }


    public outdoorPatient(String name, double systolic, double diastolic, double diabetiespoint, int year, int month, int day, String speciality, double consultationfee) {
        super(name, systolic, diastolic, diabetiespoint, year, month, day);
        this.speciality = speciality;
        this.consultationfee = consultationfee;
    }

    public double getInvoice()
    {
        return consultationfee;
    }
    public void printinfo()
    {

        System.out.println("outdoor patient");
        System.out.println(toString());
        System.out.println("and the  patients bill="+getInvoice());
    }
}


