package shape;

public class main {
    public static void main(String[] args) {
        Myobject[] sp = new Myobject[5];
//r = 2.5, 2, 1.5, 2, 3;
//h = -, 5, 4, 5, 4
        sp[0] = new Sphere(2.5);
        sp[1] = new Cone(2, 5);
        sp[2] = new Cylinder(1.5, 4);
        sp[3] = new Cone(2, 5);
        sp[4] = new Sphere(3.0);
        double v = 0.0, t;
        for (Myobject x : sp) {
            v = v + x.findVolume();
        }
        System.out.println(v);
        System.out.println();
        for(int i=0;i< sp.length;i++)
        {
            if(sp[i] instanceof Sphere)
            {
                System.out.println(sp[i].getr());
            } else if (sp[i] instanceof Cone) {
                System.out.println(sp[i].getr());

            }
            else
            {
                System.out.println(sp[i].getr());
            }
        }
    }
}
