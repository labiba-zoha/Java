public class HS3T {
    public static void main(String[] args) {
        HS3 k=new HS3("Rasid",11253,3.0f,50);

        System.out.println(k.id);
        System.out.println(k.cgp);
        System.out.println(k.credit);
        k.id=35;
        k.cgp=5;
        k.credit=100;
        System.out.println(k.id);
        System.out.println(k.cgp);
        System.out.println(k.credit);

       // HS3 c= new HS3("",0,0,0);
       // System.out.println(c.name);
       // System.out.println(c.id);
       // System.out.println(c.cgp);
       // System.out.println(c.credit);



    }
}
