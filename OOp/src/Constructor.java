public class Constructor {
    private int height;
    private int width;
    public Constructor(int x,int y)
    {
        height=x;
        width=y;
    }
    //default constructor
    public Constructor()
    {
     //nothing inside;
    }
    public int getHeight()
    {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void setHeight(int h) {
        height = h;
    }
    public void setWidth(int w)
    {
        width=w;
    }
}
