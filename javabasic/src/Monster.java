public class Monster {
    String name;
    double weight;

    public Monster(String name, double weight) {
        this.name = name;
        this.weight = weight;//100
    }


    public void increaseWeight(double weight) {
        System.out.println("New weight of monster=" + (this.weight + weight));
    }

    public boolean eat(Human h) {
        if (h.intelligence.equals("high")) {
            return true;
        } else {
            this.increaseWeight(10.0);
            return false;

        }

        //check intelligence and return a boolean value
    }

    public String scare(boolean bravery) {
//check bravery and return a string
        if (bravery == false) {
            return"Human is too brave to scare.";
        } else {

            return "Human scared";
        }
    }
}
