package ComparableInterface;

import java.util.Calendar;

public class Player implements Comparable<Player> {
    private String name;
    private int score;
    private Calendar dateOfBirth;
    public Player() {
    }
    public Player(String name, int score, int day, int month, int year) {
        this.name = name;
        this.score = score;
        Calendar dob = Calendar.getInstance();
        dob.set(Calendar.DAY_OF_MONTH, day);
        dob.set(Calendar.MONTH, month);
        dob.set(Calendar.YEAR, year);
        this.dateOfBirth = dob;
    }
    public String getName() {
        return name;
    }
    public int getScore() {
        return score;
    }
    public String getDateOfBirth() {
        return dateOfBirth.getTime().toString();
    }
    
    @Override
    public String toString() {
        return "Player [name=" + name + ", score=" + score + ", dateOfBirth=" + dateOfBirth.getTime() + "]";
    }
    public int compareTo(Player p){

        if (this.score > p.score) {
                return -1;
            } else if (this.score == p.score) {
                int name= this.name.compareTo(p.name);
                if (name== 0) {
                    int year = this.dateOfBirth.get(Calendar.YEAR) - p.dateOfBirth.get(Calendar.YEAR);
                    if (year == 0) {
                        int month = this.dateOfBirth.get(Calendar.MONTH) - p.dateOfBirth.get(Calendar.MONTH);
                        if (month == 0) {
                            return this.dateOfBirth.get(Calendar.DAY_OF_MONTH) - p.dateOfBirth.get(Calendar.DAY_OF_MONTH);
                        } else {
                            return month;
                        }
                    } else {
                        return year;
                    }
                } else {
                    return name;
                }
            } else {
                return 1;
            }
        }

    }
