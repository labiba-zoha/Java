public class Human {
    private int id;
    String intelligence;
    protected boolean bravery;

    public int getId() {
        return id;
    }
    public boolean getBravery(){
        return bravery;
    }
    {
        System.out.println("Brave humans are not scared");
        System.out.println( "Intelligent humans are not eaten.");
        System.out.println("To avoid getting scared or eaten be brave or intelligent.");
    }
    public Human(int id, String intelligence, boolean bravery){
        this.id=id;
        this.intelligence=intelligence;
        this.bravery=bravery;
    }
}

