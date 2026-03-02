import java.util.Calendar;
public class calneder {
    public static void main(String[] args) {
        Calendar date=Calendar.getInstance();//create object
        //i  calnder january=0;
        //System.out.println(date.toString());
        System.out.println(date.getTime());
       // System.out.println(date.get(Calendar.YEAR));
        //System.out.println(date.get(Calendar.MONTH));
        date.set(Calendar.YEAR,2001);
        date.set(Calendar.MONTH,11);
        date.set(Calendar.DATE,7);
        //date.set(Calendar.HOUR,);
        System.out.println(date.getTime());
        Calendar currentime=Calendar.getInstance();
        System.out.println(currentime.get(Calendar.YEAR)-(date.get(Calendar.YEAR)));



    }
}
