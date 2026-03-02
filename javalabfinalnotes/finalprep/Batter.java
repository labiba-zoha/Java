package finalprep;

import java.util.ArrayList;

public class Batter extends Cricketer{
    private ArrayList<Integer> runscored=new ArrayList<>();
    public double getAverage()
    {
        //return ;
        int sum=0;
        for(Integer x:runscored)
        {
            sum=sum+x;
        }
        return( sum/runscored.size());
    }
    public void information()
    {
        System.out.println(toString());
        System.out.println("the averge is"+getAverage());
    }

    public Batter(String name, int day, int month, int year, String country, ArrayList<Integer> runscored) throws exceptionhard {
        super(name, day, month, year, country);
        this.runscored = runscored;
    }

    public ArrayList<Integer> getRunscored() {
        return runscored;
    }

    public void setRunscored(ArrayList<Integer> runscored) {
        this.runscored = runscored;
    }

    @Override
    public String toString() {
        return super.toString()+"Batter{" +
                "runscored=" + runscored +
                '}';
    }
}
