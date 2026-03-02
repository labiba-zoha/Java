public class ArrayP8 {
    private String name;
    private double score;

    @Override
    public String toString() {
        return "ArrayP8{" +
                "name='" + name + '\'' +
                ", score=" + score +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public ArrayP8(String name, double score) {
        this.name = name;
        this.score = score;
    }
}
