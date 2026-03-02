public class Student {
    private int studentid;
    private String studentname;
    private double cgpa;

    @Override
    public String toString() {
        return "Student{" +
                "studentid=" + studentid +
                ", studentname='" + studentname + '\'' +
                ", cgpa=" + cgpa +
                '}';
    }

    public int getStudentid() {
        return studentid;
    }

    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }

    public String getStudentname() {
        return studentname;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public Student() {
    }

    public Student(int studentid, String studentname, double cgpa) {
        this.studentid = studentid;
        this.studentname = studentname;
        this.cgpa = cgpa;
    }
    public boolean equal(Student s)
    {
        if(s.studentid==this.studentid&& s.studentname.equals(this.studentname)&&s.cgpa==this.cgpa)
        {
            return true;
        }
        else {
            return false;
        }
    }

}
