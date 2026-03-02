import java.util.ArrayList;

public class Batter extends Cricketer {

    private ArrayList<Integer> runScored = new ArrayList<>();
    public Batter(String name, int day, int month, int year, String country)
    {
        super(name,day,month,year,country);
    }
    public double getAverage()
    {
        double totalScore=0;
        for(Integer x: runScored)
        {
            totalScore+=x;
        }
        return totalScore/runScored.size();
    }

    public String toString()
    {
        return super.toString()+" Average: "+getAverage();
    }



    
}
