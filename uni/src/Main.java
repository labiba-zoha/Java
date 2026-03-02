import java.util.ArrayList;
import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static ArrayList<Student>students=new ArrayList<>();
    public static ArrayList<Faculty>Faulys=new ArrayList<>();
    public static ArrayList<Course>coursess=new ArrayList<>();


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
public static boolean alreadyexitsstudent(Student s)
{
    boolean falg=false;

      for(Student s1:students)
     {
         if(s1.equal(s))
         {
             falg=true;
             break;
         }
     }
      return falg;
}


    public static boolean alreadyExistsforfaculty(Faculty f) {
        boolean flag = false;
        for (Faculty y : Faulys) {
            if (y.equal(f)) {
                flag = true;
                break;
            }
        }
        return flag;
    }


    public static boolean alreadyExistsforcourse(Course c) {
        boolean flag = false;
        for (Course z : coursess) {
            if (z.equal(c)) {
                flag = true;
                break;
            }
        }
        return flag;
    }
    public static void addstudenttoacourses( String cid,int sid)
    {
        int indexno=-1;
        boolean flag=false;
        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentid()==sid)
            {
                indexno=i;
                break;
            }
        }
        if(indexno==-1)
        {
            System.out.println("no such student");
        }
        else {

            int courseindex=-1;
            for (int i=0;i<coursess.size();i++)
            {
                if(coursess.get(i).getCoureseid().equals(cid))
                {
                    //flag=true;
                    courseindex=i;
                    break;
                }
            }
            if(courseindex==-1)
            {
                System.out.println("no such course");
            }
            else
            {
                   coursess.get(courseindex).addStudent(students.get(indexno));
                System.out.println("student sucefully added");
            }

        }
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
    public static void dropastudnt(int sid) {
        int index = -1;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentid() == sid) {
                index = i;
                break;

            }
        }
        if (index == -1) {
            System.out.println("no such student");
        } else {
            students.remove(index);
        }
    }

    public static void dropFacultyFromList( int id) {
        int index = -1;
        for (int i = 0; i < Faulys.size(); i++) {
            if (Faulys.get(i).getFacultyid() == id) {
                index = i;
                break;

            }
        }
        if (index == -1) {
            System.out.println("faculty doest exit in the list");
        } else {
            Faulys.remove(index);
            System.out.println("facluty delent sucessfuly from the list");
        }
    }
    public static void dropcourse(String id) {
        int index = -1;
        for (int i = 0; i < coursess.size(); i++) {
            if (coursess.get(i).getCoureseid().equals(id)) {
                index = i;
                break;

            }
        }
        if (index == -1) {
            System.out.println("course doest exit in the list");
        } else {
            coursess.remove(index);
            System.out.println("course delent sucessfuly from the list");
        }
    }
    public static void dropstudentfromcourse(String cid) {
        System.out.println("enter the student id");
        Scanner inp = new Scanner(System.in);
        int sid = inp.nextInt();
        boolean falg = false;
        int courseind = -1;
        for (int i = 0; i < coursess.size(); i++) {
            if (coursess.get(i).equals(cid)) {
                falg = true;
                courseind = i;
                break;
            }

        }
        if (courseind == -1) {
            System.out.println("no such course");
        } else {
            int sin = -1;

            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentid() == sid) {
                    sin = i;
                    break;
                }
            }
            if (sin == -1) {
                System.out.println("no such student");
            } else {
                coursess.get(courseind).dropstudent(sin);
                System.out.println("student delected from course");
            }
        }


    }
public static void addfacultytocourse(String cid,int fid) {
    int indexno = -1;
    boolean flag = false;
    for (int i = 0; i < Faulys.size(); i++) {
        if (Faulys.get(i).getFacultyid() == fid) {
            indexno = i;
            break;
        }
    }
    if (indexno == -1) {
        System.out.println("no such student");
    } else {

        int courseindex = -1;
        for (int i = 0; i < coursess.size(); i++) {
            if (coursess.get(i).getCoureseid().equals(cid)) {
                //flag=true;
                courseindex = i;
                break;
            }
        }
        if (courseindex == -1) {
            System.out.println("no such course");
        } else {
            coursess.get(courseindex).addFaculty(Faulys.get(indexno));
            System.out.println("student sucefully added");
        }
    }
}
public static void printstudntlistandfacultiinacourse(String cid) {
    int coursin = -1;
    for (int i = 0; i < coursess.size(); i++) {
        if (coursess.get(i).getCoureseid().equals(cid)) {
            coursin = i;
            break;
        }
    }
    if (coursin == -1) {
        System.out.println("no such course");
    } else {
        for (Student s : coursess.get(coursin).getStudentslist()) {
            System.out.println(s.toString());
        }
    }
    Faculty f=coursess.get(coursin).getFacultyies();
    System.out.println(f.toString());

}
public static void printcoursestakenbystudent(int sid)
{
    int indexno=-1;
    boolean flag=false;
    for(int i=0;i<students.size();i++)
    {
        if(students.get(i).getStudentid()==sid)
        {
            indexno=i;
            break;
        }
    }
    if(indexno==-1)
    {
        System.out.println("no such student");
    }
    else {
        for(Course c:coursess)
        {
            for (Student cousesid: c.getStudentslist())
            {
                if(cousesid.getStudentid()==sid)
                {
                    System.out.println(c.toString() );
                }
            }
        }
    }
}
public static void updatecgpa(int sid,double newcgpa)
{
    int indexno=-1;
    boolean flag=false;
    for(int i=0;i<students.size();i++)
    {
        if(students.get(i).getStudentid()==sid)
        {
            indexno=i;
            break;
        }
    }
    if(indexno==-1)
    {
        System.out.println("no such student");
    }
    else {
        students.get(indexno).setCgpa(newcgpa);
        System.out.println("updated");
    }
}
public static void didastudenttakesacertaincourse(String cid,int sid)
{
    boolean sf=false;
    for(Student s:students)
    {
        if(s.getStudentid()==sid)
        {
            sf=true;

            boolean cf=false;
            for(Course c:coursess) {
                for (Student ens : c.getStudentslist()) {
                    if (ens.getStudentid() == sid && c.getCoureseid().equals(cid)) {
                        cf = true;
                        System.out.println("student takesa certain course");
                    }

                }
                if (cf == false) {
                    System.out.println("student doest take course");
                }
                break;
            }
                if(sf==false)
                {
                    System.out.println(" no such student");
                }
            }

        }
    }
    public static void didafacultytakeaacertaincourse(int fid,String cid) {
        boolean ff=false;
        for(Faculty f:Faulys)
        {
            if(f.getFacultyid()==fid)
            {
                ff=true;
                boolean cf=false;
                for (Course c:coursess)
                {
                    if(c.getFacultyies()!=null&&c.getFacultyies().getFacultyid()==fid&&c.getCoureseid().equals(cid))
                    {
                        cf=true;
                        System.out.println("takes");
                        break;
                    }
                }
                if(cf==false)
                {
                    System.out.println("no such take is taken");
                }
                break;
            }
            if(ff==false)
            {
                System.out.println("no such student");
            }


    }

}



public


























    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        while (true)
        {
            System.out.println("enter 0 to exit");
            System.out.println("enter 1 to entry");

            int x=input.nextInt();
            if(x==0)
            {
                break;
            }
            else if (x==1) {
                while (true)
                {
                    displaymemenu();
                    char y=input.next().charAt(0);
                    if(y=='0')
                    {
                        break;
                    }
                    else if (y=='a')
                    {
                         //displaymemenu2();
                        while (true)
                        {
                            displaymemenu2();

                            int w=input.nextInt();
                            if(w==7)
                            {
                                break;
                            } else if (w==1)
                            {
                                System.out.println("enter rhe id");
                                int sid=input.nextInt();
                                System.out.println("enter teh student name");
                                String name=input.next();
                                System.out.println("enter the cgpa");
                                double cgpa=input.nextDouble();
                                Student s=new Student(sid,name,cgpa);
                                if(alreadyexitsstudent(s)==true)
                                {
                                    System.out.println("alreay exits");


                                }
                                else {
                                    System.out.println("addes to array lst");
                                    students.add(s);
                                }

                            } else if (w==2)
                            {
                                System.out.println("enter rhe id");
                                String cid=input.next();
                                System.out.println("enter teh course name");
                                String name=input.next();
                                System.out.println("enter the credit");
                                double credit=input.nextDouble();
                                Course c=new Course(cid,name,credit);
                                if(alreadyExistsforcourse(c)==true)
                                {
                                    System.out.println("alreay exits");


                                }
                                else {
                                    System.out.println("addes to array lst");
                                    coursess.add(c);
                                }

                            } else if (w==3)
                            {
                                System.out.println("enter rhe id");
                                int fid=input.nextInt();
                                System.out.println("enter teh facultyt name");
                                String name=input.next();
                                System.out.println("enter the position");
                                String pos=input.next();
                                Faculty f=new Faculty(fid,name,pos);
                                if(alreadyExistsforfaculty(f)==true)
                                {
                                    System.out.println("alreay exits");


                                }
                                else {
                                    System.out.println("addes to array lst");
                                    Faulys.add(f);
                                }
                            } else if (w==4)
                            {

                                System.out.println("add student to a course");
                                System.out.println("course the  id");
                                String courseid;
                                input.nextLine();
                                courseid=input.next();
                                int studenrid;
                                System.out.println("student id");
                                studenrid=input.nextInt();
                                addstudenttoacourses(courseid,studenrid);




                            } else if (w==5)
                            {

                                System.out.println("add facult to course");
                                String courseid;
                                System.out.println("course the  id");
                                //input.nextLine();
                                courseid=input.next();
                                int facultyid;
                                System.out.println("faculty id");
                                facultyid=input.nextInt();
                                addfacultytocourse(courseid,facultyid);


                            }
                        }


                    } else if (y=='b') {
                        while (true)
                        {
                            displaymemun3();
                            int w=input.nextInt();
                            if(w==1)
                            {
                                System.out.println("drop student from the student arraylist");
                                System.out.println("enter the studen id u want to remove from students list");
                                int sid= input.nextInt();
                                dropastudnt(sid);


                            }
                            else if (w==2) {
                                System.out.println("drop faculty from the facultyarraylist");
                                System.out.println("enter the faculty id u want to remove from students list");
                                int fid= input.nextInt();
                                dropFacultyFromList(fid);


                            }
                            else if(w==3)
                            {
                                System.out.println("drop course from the course arraylist");
                                System.out.println("enter the course id u want to remove from students list");

                                String cid=input.next();
                                dropcourse(cid);


                            }
                            else if (w==4) {

                                System.out.println("drop student from the course ");
                                System.out.println("enter the course id from where u want to remove the student");

                                String cid=input.next();
                                dropstudentfromcourse(cid);


                            }
                            else if (w==5) {

                                System.out.println("drop faculty from the course ");
                                System.out.println("enter the course id from where u want to remove the faculty");

                                String cid=input.next();

                            }
                            else if(w==7)
                            {
                                break;
                            }


                        }


                    } else if (y=='c')
                    {

                        if()

                    }

                }
                }


            }
        }



    }
