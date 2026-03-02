public class privateUniversity extends university{
    private boolean ugcApproved;
    private int nuberoftrees;

    public privateUniversity(String name, String address, int numberofDepartment, int year, int month, int day, boolean ugcApproved, int nuberoftrees) {
        super(name, address, numberofDepartment, year, month, day);
        this.ugcApproved = ugcApproved;
        this.nuberoftrees = nuberoftrees;
    }

    @Override
    public String toString() {
        return super.toString()+"privateUniversity{" +
                "ugcApproved=" + ugcApproved +
                ", nuberoftrees=" + nuberoftrees +
                '}';
    }

    public boolean isUgcApproved() {
        return ugcApproved;
    }

    public void setUgcApproved(boolean ugcApproved) {
        this.ugcApproved = ugcApproved;
    }

    public int getNuberoftrees() {
        return nuberoftrees;
    }

    public void setNuberoftrees(int nuberoftrees) {
        this.nuberoftrees = nuberoftrees;
    }

    @Override
    public void printinformation() {
        System.out.println("inside private");
        System.out.println(toString());
    }
}
