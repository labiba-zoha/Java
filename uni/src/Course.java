import java.util.ArrayList;

public class Course {
    private String coureseid;
    private String coursename;
    private double credit;
    private ArrayList<Student> studentslist = new ArrayList<>();
    private Faculty facultyies;
    private int numberofstudents;

    public Course(String coureseid, String coursename, double credit) {
        this.coureseid = coureseid;
        this.coursename = coursename;
        this.credit = credit;

    }

    public Course() {
    }

    public String getCoureseid() {
        return coureseid;
    }

    public void setCoureseid(String coureseid) {
        this.coureseid = coureseid;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    @Override
    public String toString() {
        return "Course{" +
                "coureseid='" + coureseid + '\'' +
                ", coursename='" + coursename + '\'' +
                ", credit=" + credit + " ";

    }

    public boolean equal(Course c) {
        if (this.coureseid.equals(c.coureseid) && this.coursename.equals(c.coursename) && this.credit == c.credit) {
            return true;
        } else {
            return false;
        }

    }

    public void addStudent(Student s) {
        boolean falg = true;
        for (Student s1 : studentslist) {
            if (s1.getStudentid() == s.getStudentid()) {
                falg = false;//duplicate check;
                break;
            }
        }
        if (falg == true) {
            studentslist.add(s);
           // System.out.println("studnt succefully addeed");
            numberofstudents++;
        } else {
            System.out.println("studnt is alreay in course");
        }
    }

    public ArrayList<Student> getStudentslist() {
        return studentslist;
    }

    public void setStudentslist(ArrayList<Student> studentslist) {
        this.studentslist = studentslist;
    }

    public Faculty getFacultyies() {
        return facultyies;
    }

    public void setFacultyies(Faculty facultyies) {
        this.facultyies = facultyies;
    }

    public int getNumberofstudents() {
        return numberofstudents;
    }

    public void setNumberofstudents(int numberofstudents) {
        this.numberofstudents = numberofstudents;
    }

    public void addFaculty(Faculty f) {
        this.facultyies=f;
    }

    public void dropstudent(int Std) {
        int indexno = -1;
        for (int i = 0; i < studentslist.size(); i++) {
            if (Std == studentslist.get(i).getStudentid()) {
                indexno = i;
                break;
            }
        }
        if (indexno == -1) {
            System.out.println("studnt donto exits");
        } else {
            studentslist.remove(indexno);
            numberofstudents--;
            System.out.println("studnt succesfully removed");
        }
    }

    public void dropfaculty() {

        this.facultyies=null;

    }
    public  void printstudentlist()
    {
        System.out.println(studentslist.toString());
    }
}


