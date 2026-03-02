import java.util.ArrayList;
import java.util.Scanner;

public class mainshape {
    ArrayList<Shape>shapes=new ArrayList<>();
    Scanner input=new Scanner(System.in);
    int x=input.nextInt();
    while(true)
    {


        if(x==0)
        {
           break;
        }
        else if (x==1) {
            System.out.println("Enter length and breadth:");
            double length = input.nextDouble();
            double breadth = input.nextDouble();
            Area a=new Area();
            a.rectangleArea(length,breadth);
            System.out.println(a.getArea());



        } else if (x==2) {
            System.out.println("Enter side:");
            double side = input.nextDouble();
            Area a=new Area();
           a.squareArea(side);
            System.out.println(a.getArea());
        }
        else if(x==3)
        {
            System.out.println("Enter radius:");
            double radius = input.nextDouble();
            Area a=new Area();
            a.circleArea();
            System.out.println(a.getArea());
        }
    }


}
