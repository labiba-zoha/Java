package finalexam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Arry {
    public static void main(String[] args) {
        String input = "labiba";
        ArrayList<Character> list = new ArrayList<>();
        ArrayList<points> poinys = new ArrayList<>();
        ArrayList<dumpstudent>students=new ArrayList<>();
        for (char c : input.toCharArray()) {
            list.add(c);
        }
        if (list.size() > 2) {
            list.set(2, 'z');
        }
        System.out.println(list);
        points p1 = new points(3, 4);
        points p2=new points(6,3);
        points p3=new points(10,4);
        poinys.add(p1);
        poinys.add(p2);
        poinys.add(p3);
        Collections.sort(poinys);
        for(points p: poinys) {

            System.out.println(p.toString());
        }
        students.add(new dumpstudent("eila",3.5));
        students.add(new dumpstudent("souv",3.2));
        students.add(new dumpstudent("baka",4.5));
        students.add(new dumpstudent("alir",2.5));
        students.set(2,new dumpstudent("me",5));
        students.add(1,new dumpstudent("jhorna",4));
        students.sort(new Comparator<dumpstudent>() {
            @Override
            public int compare(dumpstudent o1, dumpstudent o2) {

                if(o1.cga<o2.cga)
                {
                    return 1;
                }
                else if(o1.cga==o2.cga)
                {
                    return 0;
                }
                else {
                    return -1;
                }
            }
        });
        for(dumpstudent s:students)
        {
            System.out.println(s.toString());
        }
    }
}
    class points implements Comparable<points>{
        int x;
        int y;

        public points(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int compareTo(points o) {
            return ((this.x+this.y)-(o.x+o.y))*-1;

        }

        @Override
        public String toString() {
            return "points{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }
    class dumpstudent{
    String name;
    double cga;

        public dumpstudent(String name, double cga) {
            this.name = name;
            this.cga = cga;
        }

        @Override
        public String toString() {
            return "dumpstudent{" +
                    "name='" + name + '\'' +
                    ", cga=" + cga +
                    '}';
        }
    }


