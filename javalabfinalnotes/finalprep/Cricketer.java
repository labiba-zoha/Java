package finalprep;

import java.util.Calendar;

public class Cricketer implements Comparable<Cricketer> {
    private String name;
    private Calendar dateofbirth;
    private String country;

    @Override
    public String toString() {
        return "Cricketer{" +
                "name='" + name + '\'' +
                ", dateofbirth=" + dateofbirth.getTime() +
                ", country='" + country + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Calendar getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(Calendar dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    Calendar current = Calendar.getInstance();

    public Cricketer(String name, int day, int month, int year, String country) throws exceptionhard {
        this.name = name;
        //this.dateofbirth = dateofbirth;
        this.country = country;
        dateofbirth = Calendar.getInstance();
        dateofbirth.set(Calendar.DAY_OF_MONTH, day);
        dateofbirth.set(Calendar.MONTH, month);
        dateofbirth.set(Calendar.YEAR, year);
        int age = current.get(Calendar.YEAR) - dateofbirth.get(Calendar.YEAR);
        if (age < 18) {
            throw new exceptionhard("the player is less than 18 years old");
        }
        if ((country.equals("Bangladesh")) || (country.equals("India")) || country.equals("pakistan") || country.equals("srilanka") || country.equals("England") || country.equals("australia") || country.equals("newzeland") || country.equals("southAfrica") || country.equals("wstIndia")) {

            System.out.println(" the method is okay");
        }
        else {
            throw new exceptionhard("the country donot match");
        }


    }

    public void information() {
        System.out.println(toString());
        System.out.println("the averge is" + getAverage());
    }

    public Cricketer() {
    }

    public double getAverage() {
        return 0;
    }

    @Override
    public int compareTo(Cricketer o) {
        if (this.dateofbirth.get(Calendar.YEAR) > o.dateofbirth.get(Calendar.YEAR)) {
            return 1;
        }
        else if (this.dateofbirth.get(Calendar.YEAR) == o.dateofbirth.get(Calendar.YEAR)) {
            if (this.dateofbirth.get(Calendar.MONTH) > o.dateofbirth.get(Calendar.MONTH)) {
                return 1;
            } else if (this.dateofbirth.get(Calendar.MONTH) == o.dateofbirth.get(Calendar.MONTH)) {

                if (this.dateofbirth.get(Calendar.DAY_OF_MONTH) > o.dateofbirth.get(Calendar.DAY_OF_MONTH)) {
                    return 1;

                } else if (this.dateofbirth.get(Calendar.DAY_OF_MONTH) == o.dateofbirth.get(Calendar.DAY_OF_MONTH)) {
                    return this.name.compareTo(o.name);
                } else {
                    return -1;
                }
            } else {
                return -1;
            }
        }
        else{
                return -1;
            }


        }
    }

