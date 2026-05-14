public class Player {
    Card [] hand;
    int numberOfCards;

    public Player(Card card1, Card card2){
        hand = new Card[12];
        numberOfCards = 0;

        hand[numberOfCards] = card1;
        numberOfCards++;
        hand[numberOfCards] = card2;
        numberOfCards++;
    }

    public void hit(Card newCard){
        hand[numberOfCards] = newCard;
        numberOfCards = numberOfCards+1;

    }

    public void stand(){

    }

    public void printInfo(){
        for(int i = 0; i < numberOfCards; i = i + 1){
            hand[i].printInfo();
        }
      //  hand[0].printInfo();
        // hand[1].printInfo();
    }
    public void printDealer(){
        System.out.println("Hidden Card");

        for(int i = 1; i < numberOfCards; i = i + 1){
            hand[i].printInfo();
        }
        //print everything but the first card


    }


    public int getHandValue(){
        int sum = 0;
        for (int i = 0; i < numberOfCards; i = i + 1){
            sum = sum + hand[i].value;
        }
        return sum;

    }

    public int getDealerValue(){
        int sum = 0;
        for (int i = 0; i < numberOfCards; i = i + 1){
            if(i > 0) {
                sum = sum + hand[i].value;
            }
        }
        return sum;

    }

}
