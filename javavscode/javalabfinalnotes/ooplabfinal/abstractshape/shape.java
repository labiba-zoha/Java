package abstractshape;

public abstract class shape {
private double area;

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }
    public abstract double Rectanglearea(double lenth,double breath);
    public abstract double squarearea(double side);
    public abstract double circlearea(double radius);

}
