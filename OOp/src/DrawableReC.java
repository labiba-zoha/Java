import java.awt.*;

public class DrawableReC extends DrawableShape{
    private int x;
    private int y;
    private   int height;

    public DrawableReC(int x, int y, int height, int width) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
    }

    private int width;

    public void paintMe(Graphics g)
    {
        g.drawRect(x,y,height,width);
    }
}
