import java.lang.reflect.Array;
import java.util.ArrayList;

public class Hand {
    boolean player;
    ArrayList<Card> hand;
    int money;

    public Hand (boolean player){
        this.player = player;
        hand = new ArrayList<>();


    }

}


