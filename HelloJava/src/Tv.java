public class Tv {
    int id;
    String brand;
    double market;

    public Tv(int id,String brand, double market) {
        this.brand = brand;
        this.market = market;
        this.id=id;
    }
    void upadte(double v)
    {
        market=v;
    }
}
