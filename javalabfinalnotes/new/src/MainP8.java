import java.util.ArrayList;
import java.util.Scanner;

public class MainP8 {
    public static ArrayList<ArrayP8>student=new ArrayList<>();
    public static void decreasingsro()

    {
        for(int i=0;i<student.size();i++)
        {
            for (int j=i;j<student.size();j++)
            {
                if(student.get(i).getScore()<student.get(j).getScore())
                {
                    ArrayP8 temp=student.get(i);
                    student.set(i,student.get(j));
                    student.set(j,temp);
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter how many Student you want: ");
        int numberOfStudent = input.nextInt();

        for (int i = 0; i < numberOfStudent; i++) {
            input.nextLine();
            System.out.print("Enter Name of Student: ");
            String name = input.nextLine();

            System.out.print("Enter Score: ");
            double score = input.nextDouble();
            ArrayP8 b = new ArrayP8(name, score);
            student.add(b);
            decreasingsro();
        }
            for (ArrayP8 x : student) {
                System.out.println(x.toString());
            }


        }
    }

