package University;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(111, "Alice", 3.9);
        Student s2 = new Student(112, "Bob", 3.5);
        Student s3 = new Student(113, "Charlie", 2.8);
        Student s4 = new Student(114, "Danny", 3.1);
        Faculty f1 = new Faculty(1, "Sam", "Professor");
        Faculty f2 = new Faculty(2, "Paul", "Lecturer");
        Course c1 = new Course("CSE1116", "OOP Lab", 1.0);
        Course c2 = new Course("CSE1115", "OOP Theory", 3.0);
        c1.addStudent(s1);
        c1.addStudent(s1);
        c1.addStudent(s3);
        c1.addFaculty(f2);
        c1.printStudentList();
        c2.addStudent(s1);
        c2.addStudent(s4);
        c2.addStudent(s2);
        c2.addFaculty(f1);
        c2.printStudentList();
        c2.dropStudent(116);
        c2.printStudentList();
    }
}
