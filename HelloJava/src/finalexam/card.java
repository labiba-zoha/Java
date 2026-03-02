package finalexam;

import java.util.ArrayList;

public class card {
    String name;
    double price;
    card(String name,double price)
    {
        this.name=name;
        this.price=price;
    }


}
class cardMangaer{
    ArrayList<card>itmes;
    cardMangaer()
    {
        itmes=new ArrayList<>();

    }
    public void addItem(card item)
    {
        itmes.add(item);
    }
    public double getTotalPrice(){
        double sum=0;
        for(card item:itmes)
        {
            sum=sum+item.price;
        }
        return sum;
    }
}
