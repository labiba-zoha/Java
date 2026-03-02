package Problem3;

public class Sheep extends Animal{

    public double ComputePrice(double c) {
        double s = (getWeight() * getWeight()) / (getAge()*c);
        double p = Math.pow(s, c);
        return p;
    }
}
