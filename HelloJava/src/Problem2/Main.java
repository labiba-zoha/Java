package Problem2;

public class Main {
    public static void main(String[] args) {
        Vecle car1=new Car(1);
        Vecle bus1=new Bus(2);
        Vecle train1=new Train(3,12);
        System.out.println(car1.FindToTalPass());
        System.out.println(bus1.FindToTalPass());
        System.out.println(train1.FindToTalPass());
    }
}
