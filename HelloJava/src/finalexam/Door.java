package finalexam;

import java.util.ArrayList;
import java.util.Collections;

interface InterfaceArea {
   double getArea();


}
interface InterfacePerimater{
    double getPre();
}
 abstract class Myshape implements InterfaceArea,InterfacePerimater
{
    private double height,lenth;

    @Override
    public double getPre() {
        return 2*( height+lenth);
    }
    public double getArea()
    {
        return height*lenth;
    }
    public abstract void show();
}
class Rce extends Myshape{
    @Override
    public void show() {

    }

    public static void main(String[] args) {
       ArrayList<String>name=new ArrayList<>();
       name.add("labiba");
       name.add("apple");
        //Collections.sort(name);
        System.out.println(name);
        Collections.reverse(name);
        System.out.println(name);
        ArrayList<Integer>number=new ArrayList<>();
        number.add(4);
        number.add(1);
        //Collections.sort(number);
       // System.out.println(number);


    }


    }
