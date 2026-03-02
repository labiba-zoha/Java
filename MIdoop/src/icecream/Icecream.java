package icecream;

public class Icecream {
    private String icecreamType;
    private String icecreamCompany;
    private double icecreamPrice;

    public Icecream() {
    }

    public Icecream(String icecreamType, String icecreamCompany, double icecreamPrice) {
        this.icecreamType = icecreamType;
        this.icecreamCompany = icecreamCompany;
        this.icecreamPrice = icecreamPrice;
    }

    public String getIcecreamType() {
        return icecreamType;
    }

    public void setIcecreamType(String icecreamType) {
        this.icecreamType = icecreamType;
    }

    public String getIcecreamCompany() {
        return icecreamCompany;
    }

    public void setIcecreamCompany(String icecreamCompany) {
        this.icecreamCompany = icecreamCompany;
    }

    public double getIcecreamPrice() {
        return icecreamPrice;
    }

    public void setIcecreamPrice(double icecreamPrice) {
        this.icecreamPrice = icecreamPrice;
    }

    @Override
    public String toString() {
        return "Icecream{" +
                "icecreamType='" + icecreamType + '\'' +
                ", icecreamCompany='" + icecreamCompany + '\'' +
                ", icecreamPrice=" + icecreamPrice +
                '}';
    }
    public boolean equals(Icecream i)
    {
        if(this.icecreamType.equals(i.icecreamType)&&this.icecreamCompany.equals(i.icecreamCompany)&&this.icecreamPrice==i.icecreamPrice)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public int compare(Icecream I)
    {
        if(this.icecreamPrice>I.icecreamPrice)
        {
            return 1;
        }
        else if (this.icecreamPrice==I.icecreamPrice) {
            return 0;

        }
        else
        {
            return -1;
        }
    }
}
