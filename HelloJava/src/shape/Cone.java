package shape;

public class Cone extends Cylinder{
    public double findVolume(){
        double r1 = getr();
        double h1 = geth();
        double x = 1.0/3*Math.PI * r1*r1*h1/3.0;
        return x;
    }
    public Cone(double x, double y){super(x, y);}
}
