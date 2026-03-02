package pakage1;

import pakage1.Boxtwo;
import pakage1.mini.Circle;

public class BoxTesterTwo {
    public static void main(String[] args) {
        Boxtwo b=new Boxtwo();
        System.out.println(b.y);
        b.pubfuc();
        System.out.println(b.z);//protect acessable in same pagake.
        System.out.println(b.z);//can acess z as in same pakage
        b.profunc();//can acess protecd function as in same pakage
        Circle y=new Circle();
       // System.out.println(y.arm);//default pakage cannot be acssable in subpagake
       // System.out.println(y.c);

    }
}

