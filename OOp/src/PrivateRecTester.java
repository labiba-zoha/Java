public class PrivateRecTester {
    public static void main(String[] args) {



                PrivateRec r1 = new PrivateRec();
                r1.setHeight(12);
                r1.setWidth(5);
                PrivateRec r2=new PrivateRec();
                r2.setHeight(4);
                r2.setWidth(6);
        System.out.println("r1 height="+r1.getHeight());
        System.out.println("r1 width="+r1.getWidth());
        System.out.println("r1 area"+r1.getArea());
        System.out.println();
        System.out.println("r2 height="+r2.getHeight());
        System.out.println("r2 width="+r2.getWidth());
        System.out.println("r2 area"+r2.getArea());
        System.out.println();
        System.out.println(r1.getArea(12,12));





    }
        }



