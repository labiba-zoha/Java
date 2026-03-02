package interfaceshape;

public abstract class circle implements shape{
    @Override
    public double circlearea(double radius) {
        return 3.14*radius*radius;
    }
}
