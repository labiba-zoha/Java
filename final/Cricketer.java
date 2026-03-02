import java.util.Calendar;
public class Cricketer implements Comparable<Cricketer>{
    private String name;
    private Calendar dateOfBirth;
    private String country;

    public Cricketer(){   
    }
    public Cricketer(String name, int day, int month, int year, String country)
    {
        this.name = name;
        this. country = country;
        Calendar birth = Calendar.getInstance();
        birth.set(year, month, day);
        Calendar presentdate = Calendar.getInstance();
        dateOfBirth = birth;
        try{
        if(presentdate.get(Calendar.YEAR)-dateOfBirth.get(Calendar.YEAR) <18)
        {
            throw new UnderAgeException();
        }
        if(country != "Bangladesh" && country!="India" && country!="Pakistan"&&country!="Sri Lanka" && country!="England" && country != "Australia" && country!="New Zealand" && country !="South Africa" && country !="West Endies"  )
        {
            throw new OutOfCountryException();

        }
      
        }
        catch( Exception e)
        {
            if(e instanceof UnderAgeException)
            System.out.println(e.getMessage());
            if(e instanceof OutOfCountryException)
            System.out.println(e.getMessage());
        }
}
    public String getName()
    {
        return this.name;
    }
    public Calendar getDateOfBirth()
    {
        return this.dateOfBirth;
    }
    public String getCountry()
    {
        return this.country;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public void setDateOfBirth(Calendar birth)
    {
       this.dateOfBirth = birth;
    }
    public void setCountry(String country)
    {
       this.country=country;
    }

    public String toString()
    {
        return "Name: "+name+" Date of Birth: "+dateOfBirth.getTime()+" Country: "+country;
    }

    public double getAverage()
    {
        return 0;
    }
    public int compareTo(Cricketer cri)
    {
        if(this.getDateOfBirth().get(Calendar.YEAR)> cri.getDateOfBirth().get(Calendar.YEAR))
        return -1;
        else if(this.getDateOfBirth().get(Calendar.YEAR)== cri.getDateOfBirth().get(Calendar.YEAR))
        {
            if(this.getDateOfBirth().get(Calendar.MONTH)> cri.getDateOfBirth().get(Calendar.MONTH))
            return -1;
            else if(this.getDateOfBirth().get(Calendar.MONTH)== cri.getDateOfBirth().get(Calendar.MONTH))
            {
                if(this.getDateOfBirth().get(Calendar.DATE)> cri.getDateOfBirth().get(Calendar.DATE))
                return -1;
                else if(this.getDateOfBirth().get(Calendar.DATE)== cri.getDateOfBirth().get(Calendar.DATE))
                {
                    return this.getName().compareTo(cri.getName());
                }
                else
                return 1;
            }
            else
            return 1;
        }
        else
        return 1;
    }
    
}
