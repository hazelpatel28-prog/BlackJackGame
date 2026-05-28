import java.util.ArrayList;

public class Player {
    private ArrayList<Card> hand;
    private int numberOfCards;

    public Player(Card card1, Card card2){
        hand = new ArrayList<Card>();
        hand.add(card1);
        hand.add(card2);
        numberOfCards = 2;
    }

    // GETTER
    public ArrayList<Card> getHand() {
        return hand;
    }

    public int getNumberOfCards() {
        return hand.size();
    }

    // ADD card
    public void hit(Card newCard) {
        if (newCard.getName().equals ("Ace") && getHandValue()<=10){
            newCard.setValue(11);
        }
        hand.add(newCard);
    }

    // REMOVE card
    public Card removeCard(int index) {
        return hand.remove(index);
    }


    public void stand(){

    }

    public void printInfo(){
        for(int i = 0; i < hand.size(); i = i + 1){
            hand.get(i).printInfo();
        }
      //  hand[0].printInfo();
        // hand[1].printInfo();
    }
    public void printDealer(){
        System.out.println("Hidden Card");

        for(int i = 1; i < hand.size(); i = i + 1){
            hand.get(i).printInfo();
        }
        //print everything but the first card


    }


    public int getHandValue(){
        int sum = 0;
        for (int i = 0; i < hand.size(); i = i + 1){
            sum = sum + hand.get(i).getValue();
        }
        return sum;

    }

    public int getDealerValue(){
        int sum = 0;
        for (int i = 0; i < hand.size(); i = i + 1){
            if(i > 0) {
                sum = sum + hand.get(i).getValue();
            }
        }
        return sum;

    }

}
