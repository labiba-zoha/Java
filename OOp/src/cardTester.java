
public class cardTester {
   public int x=5;
   public static int y=10;
   public  static int getY()
   {
       return y;
   }
   public int getX()
   {
       return x;
   }



    public static void main(String[] args) {
        System.out.println(Card.name);//object create in
        Card.name="no card allowed in study";//member now no card aloowed
        Card c1 =new Card(6);
        Card c2=new Card(7);
        System.out.println(y);
        System.out.println(getY());
        //System.out.println(getX());
        //System.out.println(x);
        System.out.println(c1.getCard());
        System.out.println(c2.getCard());
        System.out.println(c2.toString());
        System.out.println(c1.name);
        System.out.println(c2.name);
        c1.name="casion royal";
        System.out.println(c2.name);
        c1.func();
        c2.func();
        c1.stafun();
        c2.stafun();
        Card.stafun();




    }
}
