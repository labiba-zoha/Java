package Problem2;

public class Train extends Vecle{
    private int noofcoaches;
    public Train(int id,int coach)
    {
        super(id);
        noofcoaches=coach;
    }

    public int getNoofcoaches() {
        return noofcoaches;
    }

    public void setNoofcoaches(int noofcoaches) {
        this.noofcoaches = noofcoaches;
    }
    public int FindToTalPass() {
        return 100*noofcoaches;
    }
}
