package abstractshape;

public abstract class square extends shape{
    //public double side;
    @Override
    public double squarearea(double side) {
        return side*side;
    }
}
