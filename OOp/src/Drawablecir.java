import java.awt.*;

public class Drawablecir extends DrawableShape {
     private int x,y,radius;
   public void paintMe(Graphics g)

    {
         g.drawOval(x,y,radius*2,radius*2);
    }
}
