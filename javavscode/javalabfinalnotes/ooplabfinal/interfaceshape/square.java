package interfaceshape;

public abstract class square implements shape {
    @Override
    public double squarearea(double side) {
        return side*side;
    }
}
