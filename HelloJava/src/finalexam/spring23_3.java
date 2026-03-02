package finalexam;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class spring23_3 {
    public static void main(String[] args) {
        ArrayList<employee>employees=new ArrayList<>();//a

        Scanner input=new Scanner(System.in);
        System.out.println("enter the n numbers to take input");
        int x=input.nextInt();
        for(int i=1;i<=x;i++) {
            String name = input.next();
            int id = input.nextInt();
            double score[] = new double[3];
            for (int j = 0; j < score.length; j++) {

                score[j] = input.nextDouble();
            }
            employee e = new employee(name, id, score);
            employees.add(e);
        }


            try { //b


                FileWriter fw = new FileWriter("C:\\Users\\asmzo\\Desktop\\A.txt");
                BufferedWriter bw = new BufferedWriter(fw);
                for(employee e:employees)
                {
                bw.write(e.name + " ");
                bw.newLine();
                bw.write(e.id + " ");
                bw.newLine();
                bw.write(e.getaveragescore() + " ");
                bw.newLine();

                 }
                bw.close();
                fw.close();

            } catch (IOException f) {
                System.out.println(f.getMessage());
            }
        ArrayList<employee2>employees1=new ArrayList<>();


        //c
        try {
            File f=new File("C:\\Users\\asmzo\\Desktop\\A.txt");//read
            Scanner sc=new Scanner(f);
            FileWriter fe=new FileWriter("C:\\Users\\asmzo\\Desktop\\sum.txt");
            BufferedWriter be=new BufferedWriter(fe);
            String newname;
            int id;
            double avg;



            while (sc.hasNext())
            {

                 newname=sc.next();

                 id=sc.nextInt();
                 avg=sc.nextDouble();
                 if(avg<5)
                 {
                     be.write(newname);
                 }
                 employee2 e1=new employee2(newname,id,avg);
                 employees1.add(e1);

            }


            sc.close();
            be.close();
            fe.close();



        }catch (IOException w)
        {
            System.out.println(w.getMessage());
        }
        //d
        employee2 max=employees1.get(0);
        for(int i=0;i<employees1.size();i++)
        {
            if(employees1.get(i).score>max.score)
            {
                max=employees1.get(i);

            }
        }
        System.out.println(max.score+max.name);






    }
}
class employee{
    String name;
    int id;
    double score[];

    public employee(String name, int id, double score[]) {
        this.name = name;
        this.id = id;
        this.score = score;
    }
    public double getaveragescore()
    {
        double sum=0;
        for(double num:score)
        {
            sum=sum+num;
        }
        return sum/score.length;
    }





}
class employee2{
    String name;
    int id;
    double score;

    public employee2(String name, int id, double score) {
        this.name = name;
        this.id = id;
        this.score = score;
    }

}
