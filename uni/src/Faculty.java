public class Faculty {
    private int facultyid;
    private String facultyname;
    private String facultyposition;

    @Override
    public String toString() {
        return "Faculty{" +
                "facultyid=" + facultyid +
                ", facultyname='" + facultyname + '\'' +
                ", facultyposition='" + facultyposition + '\'' +
                '}';
    }

    public int getFacultyid() {
        return facultyid;
    }

    public void setFacultyid(int facultyid) {
        this.facultyid = facultyid;
    }

    public String getFacultyname() {
        return facultyname;
    }

    public void setFacultyname(String facultyname) {
        this.facultyname = facultyname;
    }

    public String getFacultyposition() {
        return facultyposition;
    }

    public void setFacultyposition(String facultyposition) {
        this.facultyposition = facultyposition;
    }

    public Faculty() {
    }

    public Faculty(int facultyid, String facultyname, String facultyposition) {
        this.facultyid = facultyid;
        this.facultyname = facultyname;
        this.facultyposition = facultyposition;
    }
    public boolean equal(Faculty f)
    {
        if(f.facultyid==this.facultyid&&f.facultyname.equals(this.facultyname)&&f.facultyposition.equals(this.facultyposition))
        {
            return true;
        }
        else {
            return false;
        }
    }
}
