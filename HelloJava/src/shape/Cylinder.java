package shape;

public class Cylinder extends Myobject {
    private double h;

    public double findVolume(){
        double r1 = getr();
        double x = Math.PI * r1*r1*h;
        return x;
    }
    public Cylinder(double x, double y){super(x); h = y;}
    public double geth(){ return h; }
}
