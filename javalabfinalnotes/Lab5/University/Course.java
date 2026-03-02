package University;
import java.util.ArrayList;

public class Course {
    private String courseId;
    private String courseTitle;
    private double courseCredit;
    private ArrayList<Student> studentList = new ArrayList<Student>();
    private int numberOfStudents = 0;
    private Faculty faculty;
    public Course() {
    }
    public Course(String courseId, String courseTitle, double courseCredit) {
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.courseCredit = courseCredit;
    }
    public String getCourseId() {
        return courseId;
    }
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
    public String getCourseTitle() {
        return courseTitle;
    }
    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }
    public double getCourseCredit() {
        return courseCredit;
    }
    public void setCourseCredit(double courseCredit) {
        this.courseCredit = courseCredit;
    }
    @Override
    public String toString() {
        return "Course [courseId=" + courseId + ", courseTitle=" + courseTitle + ", courseCredit=" + courseCredit + "]";
    }
    public void addStudent(Student s){
        boolean flag = true;
        for(Student s1: this.studentList){
            if(s1.getStudentId() == s.getStudentId()){
                flag = false;
                break;
            }
        }
        if(flag){
            this.studentList.add(s);
            numberOfStudents++;
        }
        else{
            System.out.println("Student already exists in the course!");
        }
    }
    public void dropStudent(int sid){
        int studentIndex = -1;
        for(int i = 0; i<studentList.size(); i++){
            if(studentList.get(i).getStudentId() == sid){
                studentIndex = i;
                break;
            }
        }
        if(studentIndex == -1){
            System.out.println("Student is not in the course!");
        }
        else{
            studentList.remove(studentIndex);
            numberOfStudents--;
            System.out.println("Student deleted from the course successfully!");
        }
    }
    public int getNumberOfStudents() {
        return numberOfStudents;
    }
    public void addFaculty(Faculty f){
        this.faculty = f;
    }
    public void dropFaculty(){
        this.faculty = null;
    }
    
    public Faculty getFaculty() {
        return faculty;
    }
    public void printStudentList(){
        System.out.println("The students in " + this.getCourseId() + " are: ");
        for(Student s: studentList){
            System.out.println(s.toString());
        }
    }
}
