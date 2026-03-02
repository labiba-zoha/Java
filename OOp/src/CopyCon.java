public class CopyCon {
    private int height;
    private int width;
    public CopyCon(int h,int w)
    {
        height=h;
        width=w;
    }
    public CopyCon(CopyCon r)
    {
        height=r.getHeight();
        width=r.getWidth();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    public String toString() {
        return "width" + width + "and" + "height" + height;
    }
    public int getArea()
    {
        return height*width;
    }
    public void testThis()
    {
        System.out.println(this.getArea());
        CopyCon res=new CopyCon(this);
        System.out.println(res);
    }
}
