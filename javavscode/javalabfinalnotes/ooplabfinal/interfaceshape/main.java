package interfaceshape;

import abstractshape.Area;
import abstractshape.shape;

import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static ArrayList<abstractshape.shape> shapes=new ArrayList<>();

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        while(true)
        {
            System.out.println("enter1 to calcuate reclange area");
            System.out.println("enter 2 to calcute square area");
            System.out.println("enter 3 to calcute curcle area");
            System.out.println("enter 0 to eixt");
            int x=input.nextInt();
            if(x==0)
            {
                break;
            } else if (x==1)
            {
                System.out.println("enter the rec lenth");
                double len=input.nextDouble();
                System.out.println("enter the rec breth");
                double ben= input.nextDouble();
                abstractshape.shape myarea=new abstractshape.Area();
                shapes.add(myarea);
                System.out.println(myarea.Rectanglearea(len,ben));


            } else if (x==2)
            {
                System.out.println("enter the square side");
                double len=input.nextDouble();


                abstractshape.shape myarea=new abstractshape.Area();
                shapes.add(myarea);
                System.out.println( myarea.squarearea(len));
            } else if (x==3) {
                System.out.println("enter the circle side");
                double len=input.nextDouble();


                shape myarea=new Area();
                shapes.add(myarea);
                System.out.println(myarea.circlearea(len));


            }

        }
    }
}
