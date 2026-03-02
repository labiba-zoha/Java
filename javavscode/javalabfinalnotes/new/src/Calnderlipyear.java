import java.util.Calendar;

public class Calnderlipyear {
    public static void main(String[] args) {
        Calendar date=Calendar.getInstance();
        date.set(Calendar.YEAR,1994);
        int year=date.get(Calendar.YEAR);
        System.out.println(year);
        if((year%400==0)||(year%4==0&&year%100!=0))
        {
            System.out.println("the year is lipyear");
        }
        else
        {
            System.out.println("the year is not lip year");
        }
    }
}
