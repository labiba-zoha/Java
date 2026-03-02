public class PublicUniversity  extends university{
    private int numberofhalls;
    private boolean politicsAllowed;

    public PublicUniversity(String name,String address,int numobdep,int year,int month,int day,int numberofhalls, boolean politicsAllowed) {
        super(name,address,numobdep,year,month,day);
        this.numberofhalls = numberofhalls;
        this.politicsAllowed = politicsAllowed;
    }

    @Override
    public String toString() {
        return super.toString()+"PublicUniversity{" +
                "numberofhalls=" + numberofhalls +
                ", politicsAllowed=" + politicsAllowed +
                '}';
    }

    public int getNumberofhalls() {
        return numberofhalls;
    }

    public void setNumberofhalls(int numberofhalls) {
        this.numberofhalls = numberofhalls;
    }

    public boolean isPoliticsAllowed() {
        return politicsAllowed;
    }

    public void setPoliticsAllowed(boolean politicsAllowed) {
        this.politicsAllowed = politicsAllowed;
    }

    @Override
    public void printinformation() {
        System.out.println("public");
        System.out.println(toString());
    }
}

