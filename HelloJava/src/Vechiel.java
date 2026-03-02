public class Vechiel {
    private String brand;
    private  String model;
    static
    {
        System.out.println("intizating vechle class");
    }
    {
        System.out.println("intistion an instance of ");
    }

    public Vechiel() {
        System.out.println("creating a default vechle");
        brand="unknown";
    }

    public Vechiel(String brand, String model) {
        System.out.println("crating a cusmized model of brand"+brand+"and"+model);
        this.brand = brand;
        this.model = model;
    }
    public void hook()
    {
        System.out.println("the vechiel emits a honking siund");
    }
    public void hook(String sound)
    {
        System.out.println("this vechle emits a custom hooking siund"+sound);
    }
    static
    {
        System.out.println("make sure of");
    }
    public void info()
    {
        System.out.println("model="+model+"brand="+brand);
    }

    public static void main(String[] args) {
        //Vechiel defaultvec=new Vechiel();
       // defaultvec.hook();
       // defaultvec.info();
       // Vechiel truck=new Vechiel("ford","F-150");
       // truck.hook("loud horn sound");
       // truck.info();
    }

}
