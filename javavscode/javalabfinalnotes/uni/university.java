import java.util.Calendar;

public class university implements Comparable<university> {
    private String name;
    private String address;
    private Calendar dateEstablished;
    private int numberofDepartment;



    public university(String name, String address,  int numberofDepartment,int year,int month,int day) {
        this.name = name;
        this.address = address;

        this.numberofDepartment = numberofDepartment;
        dateEstablished=Calendar.getInstance();
        dateEstablished.set(Calendar.YEAR,year);
        dateEstablished.set(Calendar.MONTH,month);
        dateEstablished.set(Calendar.DAY_OF_MONTH,day);
    }

    @Override
    public String toString() {
        return "university{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", dateEstablished=" + dateEstablished .getTime()+
                ", numberofDepartment=" + numberofDepartment +
                '}';
    }











    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Calendar getDateEstablished() {
        return dateEstablished;
    }

    public void setDateEstablished(Calendar dateEstablished) {
        this.dateEstablished = dateEstablished;
    }

    public int getNumberofDepartment() {
        return numberofDepartment;
    }

    public void setNumberofDepartment(int numberofDepartment) {
        this.numberofDepartment = numberofDepartment;
    }
    public void printinformation()
    {
        System.out.println("inside university");
    }

    @Override
    public int compareTo(university o) {
        if(this.dateEstablished.get(Calendar.YEAR)>o.dateEstablished.get(Calendar.YEAR))
        {
            return -1;
        }
        else if (this.dateEstablished.get(Calendar.YEAR)==o.dateEstablished.get(Calendar.YEAR)) {
            if(this.dateEstablished.get(Calendar.MONTH)>o.dateEstablished.get(Calendar.MONTH))
            {
                return -1;
            } else if (this.dateEstablished.get(Calendar.MONTH)==o.dateEstablished.get(Calendar.MONTH)) {
                return this.dateEstablished.get(Calendar.DAY_OF_MONTH)-o.dateEstablished.get(Calendar.DAY_OF_MONTH);


            }
            else {
                return 1;
            }


        }
        else
        {
            return 1;
        }


    }
}

