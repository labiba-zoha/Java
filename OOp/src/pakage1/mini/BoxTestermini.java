package pakage1.mini;


import pakage1.Boxtwo;

public class BoxTestermini {
    public static void main(String[] args) {
        Boxtwo b=new Boxtwo();
        //Box not acess  in differnt pakace
        //System.out.println(b.z);//we cannot acess protecd in subpakage
        Circle x=new Circle();
        //System.out.println(x.c);

    }

}
