public class Rectangle4 {
    //declatartion-->direct assignment
    private int height =0;
    private int width=0;

    //intization
    {
        System.out.println("in inside the intization bloka");
        System.out.println(height);
        System.out.println(width);
        height=12;

        width=12;

    }
    //constructior
    public Rectangle4()//default
    {
        System.out.println("in inside the default constructor");
        System.out.println(height);
        System.out.println(width);
        height=15;
        width=15;
    }
    public Rectangle4(int n)
    {
        height=n;
        width=n;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void setHeight(int h) {
        height = h;
    }

    public void setWidth(int w) {
        width = w;
    }

    public Rectangle4(int h, int w)
    {
        height=h;
        width=w;
    }
    //copy rectangle
    public Rectangle4(Rectangle4 r)
    {
        height=r.getHeight();
        width=r.getWidth();
    }

}
