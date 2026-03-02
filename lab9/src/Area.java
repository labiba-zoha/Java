public class Area  extends Shape{

    public double rectangleArea(double length, double breadth){
        super.setArea(length*breadth);
        return length*breadth;
    }
    public double circleArea(double radius){
        super.setArea(3.14*radius*radius);
        return 3.14*radius*radius;
    }
    public double squareArea(double length){
        super.setArea(length*length);
        return super.getArea();
    }


}
