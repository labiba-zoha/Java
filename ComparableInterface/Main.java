package ComparableInterface;
import java.util.ArrayList;
import java.util.Collections;

public class Main{
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player("Imrul", 45, 12, 10, 1990));
        players.add(new Player("Mehedi", 56, 23, 10, 1996));
        players.add(new Player("Shakib", 48, 12, 10, 1998));
        players.add(new Player("Mehedi", 56, 12, 10, 1995));
        Collections.sort(players);
        for(Player p: players){
            System.out.println(p.toString());
        }
    }
}