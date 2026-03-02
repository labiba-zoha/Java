import java.util.ArrayList;

public class Coures {
    private String courseid;
    private String coursetitle;
    private int credit;
    private ArrayList<Student>studentlist=new ArrayList<>();

    public ArrayList<Student> getStudentlist() {
        return studentlist;
    }

    public void setStudentlist(ArrayList<Student> studentlist) {
        this.studentlist = studentlist;
    }


    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public void setNumberofstudents(int numberofstudents) {
        this.numberofstudents = numberofstudents;
    }

    private Faculty faculty;
     private int numberofstudents;

    public int getNumberofstudents() {
        return numberofstudents;
    }

    public Coures() {
    }

    public Coures(String courseid, String coursetitle, int credit) {
        this.courseid = courseid;
        this.coursetitle = coursetitle;
        this.credit = credit;

    }

    @Override
    public String toString() {
        return "Coures{" +
                "courseid='" + courseid + '\'' +
                ", coursetitle='" + coursetitle + '\'' +
                ", credit=" + credit;

    }






    public String getCoursetitle() {
        return coursetitle;
    }

    public void setCoursetitle(String coursetitle) {
        this.coursetitle = coursetitle;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public String getCourseid() {
        return courseid;
    }

    public void setCourseid(String courseid) {
        this.courseid = courseid;
    }
    public void addstudent(Student s) {
        boolean flag = true;

        for (Student s1 : studentlist) {
            if (s1.getStudentId() == s.getStudentId()) {
                flag = false; // testing duplicate
                break;
            }
        }

        if (flag) {
            studentlist.add(s);
            numberofstudents++;
            System.out.println("Student successfully added to the course");
        } else {
            System.out.println("Student already exists in the course");
        }
    }

    public void dropstudent(int id)
    {
        int studentindex=-1;
        for(int i=0;i<studentlist.size();i++)
        {
            if(id==studentlist.get(i).getStudentId())
            {
                studentindex=i;
                break;
            }
        }
        if(studentindex==-1)
        {
            System.out.println("student not in course");
        }
        else
        {
            studentlist.remove(studentindex);
            numberofstudents--;
            System.out.println("student deleteced from course");
        }

    }
    public void  addfaculty(Faculty f)
    {

            // Assign the faculty to the course
            this.faculty = f;
            System.out.println("Faculty added to the course successfully.");

    }
    public void dropfaculty()
    {
        this.faculty=null;
    }
    public void printStudentlist()
    {
        System.out.println("the studet in the"+ coursetitle+" "+"are");
        for (Student s:studentlist)
        {
            System.out.println(s.toString());
        }
    }
    public boolean equal(Coures c) {

        if (this.credit==c.credit&&(this.courseid.equals(c.courseid)) && (this.coursetitle.equals(c.coursetitle))) {
            return true;
        }
        else {
            return false;
        }
    }
}
