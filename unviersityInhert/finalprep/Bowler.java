package finalprep;

import java.util.ArrayList;

public class Bowler extends Cricketer {
    private ArrayList<Integer>runsconceded=new ArrayList<>();
    private ArrayList<Integer>wicketsTaken=new ArrayList<>();
    public double getAverage()
    {
       // return ;
        int sum=0;
        int sum2=0;
        for(Integer x:runsconceded)
        {
            sum=sum+x;
        }
        //int sum=0;
        for(Integer x:wicketsTaken)
        {
            sum2=sum2+x;
        }
        return sum/sum2;
    }
    public void information()
    {
        System.out.println(toString());
        System.out.println("the averge is"+getAverage());
    }

    public Bowler(String name, int day, int month, int year, String country, ArrayList<Integer> runsconceded, ArrayList<Integer> wicketsTaken) throws exceptionhard {
        super(name, day, month, year, country);
        this.runsconceded = runsconceded;
        this.wicketsTaken = wicketsTaken;
    }

    @Override
    public String toString() {
        return super.toString()+"Bowler{" +
                "runsconceded=" + runsconceded +
                ", wicketsTaken=" + wicketsTaken +
                '}';
    }
}
