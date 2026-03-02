package conceteinterfaceclaa;

import java.util.Calendar;

public class player {
    private String name;
    private int score;
    private Calendar dateofbirth;

    public player(String name, int score, int year,int month,int day) {
        this.name = name;
        this.score = score;
        dateofbirth=Calendar.getInstance();
        dateofbirth.set(Calendar.YEAR,year);
        dateofbirth.set(Calendar.MONTH,month);
        dateofbirth.set(Calendar.DAY_OF_MONTH,day);
    }

    @Override
    public String toString() {
        return "player{" +
                "name='" + name + '\'' +
                ", score=" + score +
                ", dateofbirth=" + dateofbirth.getTime() +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public Calendar getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(Calendar dateofbirth) {
        this.dateofbirth = dateofbirth;
    }
}
