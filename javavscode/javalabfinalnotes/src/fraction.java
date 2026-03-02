 class fraction {
    private int num;
    private int demo;

    @Override
    public String toString() {
        return this.num +"/"+this.demo;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getDemo() {
        return demo;
    }

    public void setDemo(int demo) {
        this.demo = demo;
    }

    public fraction(int num, int demo) {
        this.num = num;
        this.demo = demo;
    }
    public void add( fraction f)
    {
        int newlcm=Lcm(this.demo, f.demo);

        this.num=((newlcm/this.demo)*this.num)+((newlcm/ f.demo)*f.num);
        this.demo=Lcm(this.demo, f.demo);
        makesimple();
    }
    public int GCD(int x,int y)
    {
        if(y==0)
        {
            return x;
        }
        return GCD(y,x%y);
    }
    public int Lcm(int x,int y)
    {
        return (x*y)/GCD(x,y);
    }
    public void makesimple()
    {
        int gcd=GCD(num,demo);
        this.num=num/gcd;
        this.demo=demo/gcd;
    }
}
class frationmain{
    public static void main(String[] args) {
        fraction f1=new fraction(3,5);
        fraction f2=new fraction(1,2);
        f1.add(f2);
        System.out.println(f1.toString());

    }
}
