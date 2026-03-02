public class Student {
    private int studentId;
    private String studentname;
    private double studentcgpa;

    public Student(int studentId, String studentname, double studentcgpa) {
        this.studentId = studentId;
        this.studentname = studentname;
        this.studentcgpa = studentcgpa;
    }

    public Student() {
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentname='" + studentname + '\'' +
                ", studentcgpa=" + studentcgpa +
                '}';
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentname() {
        return studentname;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public double getStudentcgpa() {
        return studentcgpa;
    }

    public void setStudentcgpa(double studentcgpa) {
        this.studentcgpa = studentcgpa;
    }


    public boolean equal(Student s) {
        if ((this.studentId == s.studentId) && (this.studentname.equals(s.studentname)) && (this.studentcgpa == s.studentcgpa)) {
            return true;
        } else {
            return false;
        }

    }
}
