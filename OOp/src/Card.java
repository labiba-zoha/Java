public class Card {
    private int card;
    public static String name="casinon";



    public   Card() {
    }
    public  Card(int card)
    {
        this.card=card;
    }

    @Override
    public String toString() {
        return "Card{" +
                "card=" + card +
                '}';
    }

    public int getCard() {
        return card;
    }

    public void setCard(int card) {
        this.card = card;
    }
    public void func()
    {
        System.out.println("i love u");
    }
    public static void stafun()
    {
        System.out.println("i hate u");
    }


}
