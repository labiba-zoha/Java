package problem1;

public abstract class Employee {
    private int experience;
    private double score;
   public abstract double FindSalary(double c);


    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}
