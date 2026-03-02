package interfaceshape;

public class Area implements shape{
    @Override
    public double Rectanglearea(double lenth, double breath) {
        return lenth*breath;
    }

    @Override
    public double squarearea(double side) {
        return side*side;
    }

    @Override
    public double circlearea(double radius) {
        return 3.14*radius*radius;
    }
}
