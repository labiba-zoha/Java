public class CopyConTes {
    public static void main(String[] args) {
        CopyCon rec1=new CopyCon(15,15);

        System.out.println(rec1.getHeight());
        System.out.println(rec1.getWidth());

        CopyCon rec2=new CopyCon(rec1);
        System.out.println(rec2.getHeight());
        System.out.println(rec2.getWidth());
        System.out.println(rec1.toString());
        rec1.testThis();


    }
}
