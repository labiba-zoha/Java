package interfacepack;

interface InterfaceShape {
    double getArea();
    void draw();
}
class Crec implements InterfaceShape{
    private  double weight;
    private double height;
    public double getArea()
    {
        return weight*height;
    }

    public Crec(double weight, double height) {
        this.weight = weight;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("i am rectangle");
    }
}
class ctrinagle implements InterfaceShape {
    private double base;
    private double height;

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.println(" i am a triangle");
    }

    public ctrinagle(double base, double height) {
        this.base = base;
        this.height = height;
    }
}
     class Interfacetester
    {
        public static void main(String[] args) {

            InterfaceShape in;
            Crec myrec=new Crec(4,5);
            ctrinagle mytri=new ctrinagle(4,5);
            in=myrec;
            in.draw();
            System.out.println(" area of the shape"+in.getArea());
            in=mytri;
            in.draw();
            System.out.println("area of shape"+in.getArea());

        }
    }

