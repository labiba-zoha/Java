package Problem3;

public class Goat extends Animal{


    @Override
    public double ComputePrice(double c) {
        double s=(getWeight()*getWeight())/getAge();
        double p=Math.pow(s,c);
        return p;
    }
}
