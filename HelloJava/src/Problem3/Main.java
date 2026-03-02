package Problem3;

public class Main {
    public static void main(String[] args) {
        Animal goat1=new Goat();
        goat1.setAge(2);
        goat1.setWeight(15.0);
        Animal sheep1=new Sheep();
        sheep1.setAge(3);
        sheep1.setWeight(37.0);
        System.out.println(goat1.ComputePrice(0.59));
        System.out.println(sheep1.ComputePrice(0.34));

    }
}
