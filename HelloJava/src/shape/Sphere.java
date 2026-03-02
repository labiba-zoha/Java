package shape;

public class Sphere  extends Myobject{
    public double findVolume(){
        double r1 = getr();
        double x = 3.0/4.0*Math.PI * Math.pow(r1, 3);
        return x;
    }
    public Sphere(double x)
    {super(x);}

}
