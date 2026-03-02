import java.util.Calendar;
public class CalendarDemo{
    public static void main(String[] args) {
        Calendar date = Calendar.getInstance();
        // System.out.println(date.getTime());
        // System.out.println(date.get(Calendar.YEAR));
        // System.out.println(date.get(Calendar.MONTH));
        date.set(Calendar.YEAR, 2000);
        date.set(Calendar.MONTH, 9);
        date.set(Calendar.DATE, 30);
        System.out.println(date.getTime());
        Calendar currentDate = Calendar.getInstance();
        System.out.println(currentDate.get(Calendar.YEAR) - date.get(Calendar.YEAR));
    }
}