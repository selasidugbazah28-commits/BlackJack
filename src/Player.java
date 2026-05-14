public class Player {
    int totalValue = 0;
    Card[] Hand;
    int handSize = 0;

    public Player(Card card1, Card card2) {
        //initialize 2 card hand
        Hand = new Card[2];
        Hand[0] = card1;
        handSize++;
        Hand[1] = card2;
        handSize = 2;
        //getHandValue();
    }

    public void hit(Card newCard) {
        Card[] newHand = new Card[handSize + 1];
        handSize++;

        for (int i = 0; i < Hand.length; i++) {
            newHand[i] = Hand[i];
        }
        newHand[handSize - 1] = newCard;
        Hand = newHand;
        printInfo();
        System.out.println("========================");
    }

    public void stand() {

    }

    public void printInfo() {
        for (int i = 0; i < Hand.length; i++) {
            Hand[i].printInfo();
        }
    }

    public int getHandValue () {
        int sum = 0;
        for (int i = 0; i < handSize; i++) {
            sum = sum + Hand[i].value;
        }
        return sum;
    }

    public int getDealerValue () {
        int sum = 0;
        for (int i = 0; i < handSize; i++) {
            if( i != 1) {
                sum = sum + Hand[i].value;
            }
        }
        return sum;
    }



        }


