public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    @Override
    public String toString() {
         return this.numerator + " / " + this.denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }
    public  void add(Fraction fraction)
    {
          int newlcm=LCM(this.denominator, fraction.denominator);
          int newNomi=(newlcm/this.denominator)*this.numerator+(newlcm/ fraction.denominator)*fraction.numerator;
          this.numerator=newNomi;
          this.denominator=newlcm;
          makesimple();

    }
    public void sub(Fraction fraction) {
        int newlcm = LCM(this.denominator, fraction.denominator);
        int newNomi = (newlcm / this.denominator) * this.numerator - (newlcm / fraction.denominator) * fraction.numerator;
        this.numerator = newNomi;
        this.denominator = newlcm;
        makesimple();
    }

    public  void multi(Fraction fraction)
    {
           int newNomi=this.numerator* fraction.numerator;
           this.numerator=newNomi;
           int newdom=this.denominator* fraction.denominator;
           this.denominator=newdom;
        makesimple();
    }
    public  void division(Fraction fraction)
    {
        int newNomi=this.numerator* fraction.denominator;
        this.numerator=newNomi;
        int newdom=this.denominator* fraction.numerator;
        this.denominator=newdom;
        makesimple();
    }
    public int GCD(int x,int y)
    {
        if(y==0)
            return x;

        return GCD(y, (x % y));

    }
   public int LCM(int x,int y)
    {
        return (x*y)/GCD(x,y);
    }
    private void makesimple()
    {
        int gcd=GCD(this.numerator,this.denominator);
        this.numerator=numerator/gcd;
        this.denominator=denominator/gcd;
    }




}
