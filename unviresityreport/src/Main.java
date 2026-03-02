import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Student> students = new ArrayList<>();
    public static ArrayList<Faculty> faculties = new ArrayList<>();
    public static ArrayList<Coures> coureslist = new ArrayList<>();


    public static boolean alreadyExistsforstudent(Student s) {
        boolean flag = false;
        for (Student x : students) {
            if (x.equal(s)) {
                flag = true;
                break;
            }
        }
        return flag;
    }

    public static boolean alreadyExistsforfaculty(Faculty f) {
        boolean flag = false;
        for (Faculty y : faculties) {
            if (y.equal(f)) {
                flag = true;
                break;
            }
        }
        return flag;
    }

    public static boolean alreadyExistsforcourse(Coures c) {
        boolean flag = false;
        for (Coures z : coureslist) {
            if (z.equal(c)) {
                flag = true;
                break;
            }
        }
        return flag;
    }

    public static void displaymemenu() {
        System.out.println("Enter a to add ");
        System.out.println("enter b to dete");
        System.out.println("enter c to update");
        System.out.println("enter d to print");
        System.out.println("enter e to search");
        System.out.println("enter 0 to exit");

    }

    public static void displaymemenu2() {
        System.out.println("Enter 1 to add stuednt ");
        System.out.println("enter 2 to add course");
        System.out.println("enter 3 to add faculty");
        System.out.println("enter 4 to add student to course");
        System.out.println("enter 5 to add faculty to course");
        System.out.println("enter 7 to stop adding");

    }
    public static void displaymemun3()
    {
        System.out.println("Enter 1 to delete stuednt ");
        System.out.println("enter 2 to delte faclty");
        System.out.println("enter 3 to delete course");
        System.out.println("enter 4 to drop student from course");
        System.out.println("enter 5 to drop faculty from course");
        System.out.println("enter 7 to stop adding");

    }
    public static void printmenu()
    {
        System.out.println("enter 1 to  Print all students");
        System.out.println("enter 2 to Print all course");
        System.out.println("enter 3 to Print all faculties ");
        System.out.println("enter 4 to Print information of a student ");
        System.out.println("enter 5 to Print information of a course");
        System.out.println("enter 6 to Print information of a faculty ");
        System.out.println("enter 7 to Print student list and faculty information of a course");
        System.out.println("enter 8 to print courses taken by a student ");
        System.out.println("enter 9 to exit");
    }
    public static void displaymemun4()
    {
        System.out.println("Enter 1 to update stuednt cgpa ");
        System.out.println("enter 2 to update course credit ");
        System.out.println("enter 3 to update faculty postion");
        System.out.println("enter 5 to exit");


    }
    public static void searchmenu()
    {
        System.out.println("Enter 1 to Search a Student ");
        System.out.println("enter 2 to Search a Course");
        System.out.println("enter 3 to Search a Faculty");
        System.out.println("enter 4 to Search whether a student takes a course");
        System.out.println("enter 5 to Search whether a faculty teaches a course");
        System.out.println("enter 6 to Search courses taken by a student");
        System.out.println("enter 7 to Search courses taught by a faculty");

        System.out.println("enter 9 end");


    }


    public static void addstudenttocourse(String courseid, int studentid) {
        boolean flag = true;
        int x = -1;

        for (int i = 0; i < coureslist.size(); i++) {
            if (coureslist.get(i).getCourseid().equals(courseid)) {
                x = i;
                break;
            }
        }

        if (x != -1) {
            System.out.println("Course found");
            int y = -1;

            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == studentid) {
                    System.out.println("Student and course both found");
                    y = i;
                    break;
                }
            }

            if (y == -1) {
                System.out.println("Student not found");
            } else {
                for (Student s : coureslist.get(x).getStudentlist()) {
                    if (s.getStudentId() == studentid) {
                        flag = false; // testing duplicate
                        break;
                    }
                }

                if (flag) {
                    coureslist.get(x).addstudent(students.get(y));
                    System.out.println("Added student to course");
                } else {
                    System.out.println("Student already exists in the course");
                }
            }
        } else {
            System.out.println("No course like that, so no need to add student");
        }
    }

    public static void addfacultytocourse(String courseid, int facultyid) {
        boolean courseFound = false;
        int courseIndex = -1;

        // Check if the course exists
        for (int i = 0; i < coureslist.size(); i++) {
            if (coureslist.get(i).getCourseid().equals(courseid)) {
                courseIndex = i;
                courseFound = true;
                break;
            }
        }

        if (courseFound) {
            System.out.println("Course found");
            int facultyIndex = -1;

            // Check if the faculty exists
            for (int i = 0; i < faculties.size(); i++) {
                if (faculties.get(i).getFacultyid() == facultyid) {
                    facultyIndex = i;
                    System.out.println("Faculty found");
                    break;
                }
            }

            if (facultyIndex != -1) {
                 {
                    // Add faculty to the course
                    coureslist.get(courseIndex).addfaculty(faculties.get(facultyIndex));
                    System.out.println("Added faculty to course");
                }
            } else {
                System.out.println("aculty not found");
            }
        } else {
            System.out.println("No course like that, so no need to add faculty");
        }
    }




    public  static void dropStudentFromStudents(int id)
    {
        int index=-1;
        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==id)
            {
                index=i;
                break;

            }
        }
        if(index==-1)
        {
            System.out.println("student doest exit in the list");
        }
        else
        {
            students.remove(index);
            System.out.println("student delent sucessfuly from the list");
        }

    }
    public static void dropFacultyFromList( int id) {
        int index = -1;
        for (int i = 0; i < faculties.size(); i++) {
            if (faculties.get(i).getFacultyid() == id) {
                index = i;
                break;

            }
        }
        if (index == -1) {
            System.out.println("faculty doest exit in the list");
        } else {
            faculties.remove(index);
            System.out.println("facluty delent sucessfuly from the list");
        }
    }
    public static void dropcourse(String id) {
        int index = -1;
        for (int i = 0; i < coureslist.size(); i++) {
            if (coureslist.get(i).getCourseid().equals(id)) {
                index = i;
                break;

            }
        }
        if (index == -1) {
            System.out.println("course doest exit in the list");
        } else {
            coureslist.remove(index);
            System.out.println("course delent sucessfuly from the list");
        }
    }
    public static void dropstudentfromcourse( String coureseid)
    {

        System.out.println("Enter the student id you want to remove from the course " + coureseid + ":");
        Scanner scanner = new Scanner(System.in);
        int studentId = scanner.nextInt();
        boolean courseFound = false;

        for (Coures course : coureslist) {
            if (course.getCourseid().equals(coureseid)) {
                course.dropstudent(studentId);
                System.out.println("Student dropped successfully from the course.");
                courseFound = true;
                break;
            }
        }

        if (courseFound==false) {
            System.out.println("Course not found.");
        }
    }


    public static void dropFacultyFromCourse( String coureseid)
    {
        System.out.println("enter the faculty id u want to remove from the course from"+" "+coureseid);
        Scanner input2=new Scanner(System.in);
        int stuid=input2.nextInt();
        boolean flag=false;
        for(Coures c:coureslist)
        {
            if(c.getCourseid().equals(coureseid))
            {
                c.dropfaculty();
                System.out.println("faculty droped sucessfuly from the course");
                flag=true;
                break;
            }
        }
        if(flag==false)
        {
            System.out.println("coures not found");
        }

    }
    public static void printallstudent() {
        System.out.println("printing all students");
        for (Student y : students) {
            System.out.println(y.toString());
        }

    }
    public static void printallcourses() {
        System.out.println("printing all courses");
        for (Coures y : coureslist) {
            System.out.println(y.toString());


        }
    }
    public static void printallfacultiess() {
        System.out.println("print all faculties");
        for (Faculty z : faculties) {
            System.out.println(z.toString());
        }
    }
    public static void printastuentinfor(int stuid)
    {
        boolean flag = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == stuid) {
                flag = true;
                System.out.println(students.get(i).toString());
                break;
            }


        }
        if (flag == false) {
            System.out.println("no such student exits");
        }
    }
    public static void printacourseinfors(String courseid)
    {
        boolean flag = false;
        for (int i = 0; i < coureslist.size(); i++) {
            if (coureslist.get(i).getCourseid().equals(courseid)) {
                flag = true;
                System.out.println(coureslist.get(i).toString());
                break;
            }


        }
        if (flag == false) {
            System.out.println("no such course exits");
        }

    }
    public static void printafacultyinformations(int facid)
    {
        boolean falg=false;
        for(int i=0;i<faculties.size();i++)
        {
            if(faculties.get(i).getFacultyid()==facid)
            {
                falg=true;
                System.out.println(faculties.get(i).toString());
                break;
            }
        }
        if(falg==false)
        {
            System.out.println("no such faculty exits");
        }
    }
    public static void printStudentsAndFacultyInACourse(String cid) {
        int index = -1;

        for (int i = 0; i < coureslist.size(); i++) {
            if (coureslist.get(i).getCourseid().equals(cid)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("No course found");
        } else {
            System.out.println("Students in the Course:");
            for (Student student : coureslist.get(index).getStudentlist()) {
                System.out.println(student.toString());
            }

            Faculty faculty = coureslist.get(index).getFaculty();
            if (faculty != null) {
                System.out.println("Faculty in the Course:");
                System.out.println(faculty.toString());
            } else {
                System.out.println("No faculty assigned to the course");
            }
        }
    }

    public static void printCoursesTakenByStudent(int studentId) {
        int studentIndex = -1;

        // Loop to find the index of the student
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == studentId) {
                studentIndex = i;
                break;
            }
        }

        if (studentIndex == -1) {
            System.out.println("No student found with ID " + studentId);
        } else {
            System.out.println("Courses taken by the Student:");

            // Directly work with the student found in the loop
            for (Coures course : coureslist) {
                for (Student courseStudent : course.getStudentlist()) {
                    if (courseStudent.getStudentId() == studentId) {
                        System.out.println(course.toString());
                        break;
                    }
                }
            }
        }
    }
    public static void searchAStudent(int sid)
    {
        boolean falg=false;
        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==sid)
            {
                System.out.println("student found");
                System.out.println(students.get(i).toString());
                falg=true;
                break;
            }

        }
        if(falg==false)
        {
            System.out.println("studnet not found");
        }
    }
    public static void SerchACourse(String cid)
    {
        boolean falg=false;
        for(int i=0;i<coureslist.size();i++)
        {
            if(coureslist.get(i).getCourseid().equals(cid))
            {
                System.out.println("course found");
                System.out.println(coureslist.get(i).toString());
                falg=true;
                break;
            }

        }
        if(falg==false)
        {
            System.out.println("course not found");
        }
    }
    public static void searchAFaculty(int fid)
    {
        boolean falg=false;
        for(int i=0;i<faculties.size();i++)
        {
            if(faculties.get(i).getFacultyid()==fid)
            {
                System.out.println("faculty found");
                System.out.println(faculties.get(i).toString());
                falg=true;
                break;
            }

        }
        if(falg==false)
        {
            System.out.println("faculty not found");
        }
    }

    public static void updateAStudentCgs(int sid,double new_gd)
    {
        int index=-1;

        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==sid)
            {
                index=i;
                break;
            }
        }
        if(index==-1)
        {
            System.out.println("not found");
        }
        else
        {
            students.get(index).setStudentcgpa(new_gd);
            System.out.println("udpated");
        }
    }
    public static void updateacoures(String cid,int credit)
    {
        int index=-1;
        for(int i=0;i<coureslist.size();i++)
        {
            if(coureslist.get(i).getCourseid().equals(cid))
            {
                index=i;
                break;
            }
        }
        if(index==-1)
        {
            System.out.println("not found");
        }
        else
        {
            coureslist.get(index).setCredit(credit);
            System.out.println("udpated");
        }
    }

    public static void updateAfacultyPostion(int fid,String pos)
    {
        int index=-1;
        for(int i=0;i<faculties.size();i++)
        {
            if(faculties.get(i).getFacultyid()==fid)
            {
                index=i;
                break;
            }
        }
        if(index==-1)
        {
            System.out.println("not found");
        }
        else
        {
            faculties.get(index).setFacultyposition(pos);
            System.out.println("udpated");
        }
    }
    public static void didStudentTakeACertainCourse(int sid, String cid) {
        boolean sF = false;

        for (Student s : students) {
            if (s.getStudentId() == sid) {
                sF = true;

                boolean courF = false;

                for (Coures c : coureslist) {
                    for (Student ens: c.getStudentlist()) {
                        if (ens.getStudentId() == sid && c.getCourseid().equals(cid)) {
                            courF = true;
                            System.out.println("Student takes the course.");
                        }
                    }
                }

                if (courF == false) {
                    System.out.println("Student doesn't take such course");
                }

                break;
            }

            if (sF == false) {
                System.out.println("No such student.");
            }


        }
    }
    public static void didafacultytakesacertainCourse(int fid,String cid)
    {
        boolean ff = false;

        for (Faculty faculty : faculties) {
            if (faculty.getFacultyid() == fid) {
                ff = true;

                boolean cf = false;

                for (Coures c : coureslist) {
                    if (c.getFaculty() != null && c.getFaculty().getFacultyid() == fid
                            && c.getCourseid().equals(cid)) {
                        cf = true;
                        System.out.println("Faculty teaches the course.");
                        break;
                    }
                }

                if (cf==false) {
                    System.out.println("Faculty doesn't teach such course.");
                }
                break; // No need to continue searching once the faculty is found
            }
        }

        if (ff==false) {
            System.out.println("No such faculty.");
        }
    }
    public static void findwhichcouresastudenthastaken(int sid) {
        boolean sF = false;

        for (Student s : students) {
            if (s.getStudentId() == sid) {
                sF = true;

                boolean courF = false;

                for (Coures c : coureslist) {
                    for (Student ens : c.getStudentlist()) {
                        if (ens.getStudentId() == sid ) {
                            courF = true;
                            System.out.println(c.toString());
                        }
                    }
                }

                if (courF == false) {
                    System.out.println("Student doesn't take such course");
                }

                break;
            }

            if (sF == false) {
                System.out.println("No such student.");
            }
        }
    }
    public static void findcouresafacultyhasteaching(int fid)
    {
        boolean ff = false;

        for (Faculty faculty : faculties) {
            if (faculty.getFacultyid() == fid) {
                ff = true;

                System.out.println("Courses taught by the faculty:");

                for (Coures c : coureslist) {
                    if (c.getFaculty() != null && c.getFaculty().getFacultyid() == fid) {
                        System.out.println(c.toString());
                    }
                }
                break; // No need to continue searching once the faculty is found
            }
        }

        if (ff==false) {
            System.out.println("No such faculty.");
        }
    }
    public static Coures findmax()
    {
        Coures max=coureslist.get(0);
        for(Coures c:coureslist)
        {
            if(c.getCredit()> max.getCredit())
            {
                max=c;
            }
        }
        return max;
    }
    public  static void sortbycgpa()
    {
        for(int i=0;i<students.size();i++)
        {
            for(int j=i;j<students.size();j++)
            {
                if(students.get(i).getStudentcgpa()>students.get(j).getStudentcgpa())
                {
                    Student temp=students.get(i);
                    students.set(i,students.get(j));
                    students.set(j,temp);
                }
            }
        }
    }





    public static void main(String[] args) {

           Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("enter 1 to enter the database");
            System.out.println(("enter 0 to exit the data base"));
            int choice = input.nextInt();
             if(choice==0)
             {
                 System.out.println("exiting all programm");
                 break;
             }

               else if (choice==1) {
                   while (true) {
                    displaymemenu();
                    char alp = input.next().charAt(0);
                    if (alp == 'a') {
                        while (true) {
                            displaymemenu2();
                            int x = input.nextInt();

                            if (x == 1) {
                                System.out.println("u are here to add student");
                                System.out.println("enter the student id");
                                int id = input.nextInt();
                                System.out.println("enter rhe student name");
                                input.nextLine();
                                String name = input.nextLine();
                                ;
                                System.out.println("enter the student cgpa");
                                double cgpa = input.nextDouble();
                                Student s = new Student(id, name, cgpa);
                                if (alreadyExistsforstudent(s) == true) {
                                    System.out.println("already in the list");
                                } else {
                                    students.add(s);
                                    System.out.println("student added sucessful is the list");
                                }
                            } else if (x == 2) {
                                System.out.println("here u add course");
                                System.out.println("enter the course id");
                                input.nextLine();
                                String id = input.nextLine();
                                System.out.println("enter the course name");
                                //input.nextLine();
                                String name = input.nextLine();

                                System.out.println("enter the course credit");
                                int credit = input.nextInt();
                                Coures c = new Coures(id, name, credit);
                                if (alreadyExistsforcourse(c) == true) {
                                    System.out.println("already in the list");
                                } else {
                                    coureslist.add(c);
                                    System.out.println("course  added sucessful is the courselist");


                                }


                            } else if (x == 3) {
                                System.out.println("here u add facult");

                                System.out.println("enter the faculty id");
                                int id = input.nextInt();
                                System.out.println("enter the faculty name");
                                input.nextLine();
                                String name = input.nextLine();
                                System.out.println("enter the faculty postion");
                                //input.nextLine();
                                String postion = input.nextLine();
                                Faculty f = new Faculty(id, name, postion);
                                if (alreadyExistsforfaculty(f) == true) {
                                    System.out.println("already in the list");
                                } else {
                                    faculties.add(f);
                                    System.out.println("faculty added sucessful is the faculylist");

                                }


                            } else if (x == 4) {
                                System.out.println("add student to a course");
                                System.out.println("course the  id");
                                String courseid;
                                input.nextLine();
                                courseid=input.nextLine();
                                int studenrid;
                                System.out.println("student id");
                                studenrid=input.nextInt();
                                addstudenttocourse(courseid,studenrid);


                            }
                            else if (x == 5) {
                                System.out.println("add facult to course");
                                String courseid;
                                System.out.println("course the  id");
                                input.nextLine();
                                courseid=input.nextLine();
                                int facultyid;
                                System.out.println("faculty id");
                                facultyid=input.nextInt();

                              addfacultytocourse(courseid,facultyid);


                            }


                            else if (x == 7) {
                                break;
                            }
                        }
                    }
                    else if (alp=='b') {
                        while(true)
                        {
                            displaymemun3();
                            int x=input.nextInt();
                            if(x==1)
                            {
                                System.out.println("drop student from the student arraylist");
                                System.out.println("enter the studen id u want to remove from students list");
                                int y= input.nextInt();
                                dropStudentFromStudents(y);

                            }
                            else if (x==2) {
                                System.out.println("drop faculty from the facultyarraylist");
                                System.out.println("enter the faculty id u want to remove from students list");
                                int y= input.nextInt();
                                dropFacultyFromList(y);

                            }
                            else if(x==3)
                            {
                                System.out.println("drop course from the course arraylist");
                                System.out.println("enter the course id u want to remove from students list");
                                input.nextLine();
                                String y=input.nextLine();
                                dropcourse(y);

                            }
                            else if (x==4) {

                                System.out.println("drop student from the course ");
                                System.out.println("enter the course id from where u want to remove the student");
                                input.nextLine();
                                String y=input.nextLine();
                                dropstudentfromcourse(y);

                            }
                            else if (x==5) {

                                System.out.println("drop faculty from the course ");
                                System.out.println("enter the course id from where u want to remove the faculty");
                                input.nextLine();
                                String y=input.nextLine();
                                dropFacultyFromCourse(y);
                            }
                            else if(x==7)
                            {
                                break;
                            }


                        }
                        }
                    else if (alp=='c') {


                        while(true)

                        {  displaymemun4();
                            int x=input.nextInt();
                            if(x==5)
                            {
                                break;
                            }
                            else if (x==1) {
                                System.out.println("update student cgpa");
                                System.out.println("enter student id");
                                int sid=input.nextInt();
                                System.out.println("enter the new cgpa");
                                double cgpa=input.nextDouble();
                                updateAStudentCgs(sid,cgpa);


                            }
                            else if (x==2) {
                                System.out.println("update course creid");
                                System.out.println("enter course id");
                                input.nextLine();
                                String cid=input.nextLine();
                                System.out.println("enter the new credit");
                               int cre=input.nextInt();
                               updateacoures(cid,cre);


                            }
                            else if (x==3) {
                                System.out.println("update faculty postion");
                                System.out.println("enter faculty id");
                               int fid=input.nextInt();
                                System.out.println("enter the new positoin");
                                input.nextLine();
                                String pos=input.nextLine();
                                updateAfacultyPostion(fid,pos);

                            }
                        }



                    }
                    else if(alp=='d')
                    {
                      
                        while(true)
                        {
                            printmenu();
                            int x=input.nextInt();
                            if(x==9)
                            {
                                break;
                            }
                            else if (x==1) {
                               printallstudent();

                            }
                            else if (x==2) {

                                printallcourses();
                                }

                            else if (x==3) {

                                    printallfacultiess();

                                }

                            else if (x==4) {
                                System.out.println("print information of a student");
                                System.out.println("enter the studen id");
                                int studentid = input.nextInt();
                                printastuentinfor(studentid);

                            }
                            else if (x==5) {

                                System.out.println("print information of a course");
                                System.out.println("enter the course id");
                                input.nextLine();
                                String couurseid = input.nextLine();
                               printacourseinfors(couurseid);
                            }
                            else if (x==6) {

                                System.out.println("print information of a faculty");
                                System.out.println("enter the faculty id");
                                int facultyid = input.nextInt();
                                printafacultyinformations(facultyid);

                            }
                            else if (x==7) {
                                System.out.println("print studentslist and faculities in a course");
                               // System.out.println("print information of a course");
                                System.out.println("enter the course id");
                                input.nextLine();
                                String couurseid = input.nextLine();
                               printStudentsAndFacultyInACourse(couurseid);




                            }
                            else if(x==8)
                            {
                                System.out.println("print course taken by a student");
                                System.out.println("print information of a student");
                                System.out.println("enter the studen id");
                                int studentid = input.nextInt();
                                printCoursesTakenByStudent(studentid);


                            }


                        }
                        }
                    else if (alp=='e') {

                        while(true)
                        {
                            searchmenu();
                            int x=input.nextInt();
                            if(x==9)
                            {
                                break;
                            }
                            else if (x==1) {
                                System.out.println(" search a student");
                                System.out.println("enter the student id");
                                int sid=input.nextInt();
                                searchAStudent(sid);


                            }
                            else if (x==2) {
                                System.out.println(" search a course");
                                System.out.println("enter the course id");
                                input.nextLine();
                               String cid=input.nextLine();
                               SerchACourse(cid);



                            }
                            else if (x==3) {
                                System.out.println(" search a faculty");
                                System.out.println("enter the faculty id");
                                int fid=input.nextInt();
                                searchAFaculty(fid);



                            }
                               else if (x==4) {
                                System.out.println(" search  whether a student takes a course");
                                System.out.println("enter the student id");
                                int sid=input.nextInt();
                                //System.out.println(" search a course");
                                System.out.println("enter the course id");
                                input.nextLine();
                                String cid=input.nextLine();
                               didStudentTakeACertainCourse(sid,cid);


                            } else if (x==5)
                            {
                                System.out.println( "Search whether a faculty teaches a course");
                                //System.out.println(" search a faculty");
                                System.out.println("enter the faculty id");
                                int fid=input.nextInt();
                                //System.out.println(" search a course");
                                System.out.println("enter the course id");
                                input.nextLine();
                                String cid=input.nextLine();
                                didafacultytakesacertainCourse(fid,cid);


                            } else if (x==6)
                            {
                                System.out.println("Search courses taken by a student mean which coures a certain studnt has taken");

                                System.out.println("enter the student id");
                                int sid=input.nextInt();
                                findwhichcouresastudenthastaken(sid);




                            } else if (x==7)
                            {
                                System.out.println( "Search courses taught by a faculty mean which coures a certain faculty has taught");
                                //System.out.println(" search a faculty");
                                System.out.println("enter the faculty id");
                                int fid=input.nextInt();
                                findcouresafacultyhasteaching(fid);


                            }
                        }


                    }
                    else if (alp=='f') {
                        while (true)
                        {
                            int x=input.nextInt();
                            if(x==3)
                            {
                                break;
                            }
                            else if (x==1) {
                                System.out.println("find the course with maxium cgpa");
                                System.out.println(findmax().toString());


                            } else if (x==2) {
                                System.out.println("sort studnet based on cgap");
                                sortbycgpa();

                            }
                        }

                    } else if(alp=='0')
                    {
                        break;

                }

             }

             }


        }
    }
}