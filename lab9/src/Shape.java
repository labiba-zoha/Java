public abstract class Shape {
    public double area;

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }
    public abstract rectangleArea(double lenth,double breath);
    public abstract circleArea(double side);
    public abstract squareArea(double radius);
}
