package pakage1.mini;
import pakagetwo.Point;

public class Circle {
    private int radius;
     Point center;//we can declar object as variable datatype like int float

    public Circle(int radius,Point center) {
        this.radius = radius;
        this.center=center;
    }

    public Circle() {
        //radius=1;
        center=new Point();


    }

    public Point getCenter() {
        return center;
    }

    public void setCenter(Point center) {
        this.center = center;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}

