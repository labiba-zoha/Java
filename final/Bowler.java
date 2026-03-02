import java.util.ArrayList;

public class Bowler extends Cricketer{
    private ArrayList<Integer> runConceded = new ArrayList<>();
    private ArrayList<Integer> wicketsTaken = new ArrayList<>();

    public Bowler(String name, int day, int month, int year, String country)
    {
        super(name,day,month,year,country);
    }

    public double getAverage()
    {
        double totalRunConceded =0;
        for(Integer x: runConceded)
        {
            totalRunConceded += x;
        }
        double totalWicketsTaken =0;
        for(Integer x: wicketsTaken)
        {
            totalWicketsTaken += x;
        }

        return totalRunConceded/totalWicketsTaken;
    }
    public String toString()
    {
        return super.toString()+" Average: "+getAverage();
    }


    
}
