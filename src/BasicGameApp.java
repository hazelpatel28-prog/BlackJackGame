//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BasicGameApp implements Runnable, KeyListener{

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;


    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //
    Card [] deck;
    Player player;
    Player dealer;
    int deckIndex = 0;
    int gameState;
    int money;
    int currentBet;

    boolean gameOver = false;





    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor
        setUpGraphics();
        deck = getShuffledDeck();
        player = new Player(deck[deckIndex],deck[deckIndex+1]);
        deckIndex=deckIndex+2;
        dealer =  new Player(deck[deckIndex],deck[deckIndex+1]);
        deckIndex=deckIndex+2;

        //player.hit(deck[deckIndex]);
        //deckIndex++;
        //player.hit(deck[deckIndex]);
        //deckIndex++;
        //player.hit(deck[deckIndex]);

        System.out.println("Player's cards");
        player.printInfo();
        System.out.println("==============");
        System.out.println("Dealer's cards");
        dealer.printInfo();
        System.out.println("==============");

        //System.out.println("boom");
        for(int i = 0; i < deck.length; i++){
           // deck[i].printInfo();
        }

        //variable and objects
        //create (construct) the objects needed for the game





    }
    // end BasicGameApp constructor

    public void moveThings() {
        //call the move() code for each object  -

    }

    public Card [] getShuffledDeck(){
        String [] suites = {"Hearts", "Clubs", "Diamonds", "Spades"};
        String [] names = {"Ace", "Jack", "Queen", "King", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

        Card [] gameDeck = new Card[52];
        int placeInDeck = 0;

        // makes unshuffled, sorted deck
        for(int i = 0; i < suites.length; i = i + 1){
            for(int j = 0; j < names.length; j = j + 1){
                gameDeck[placeInDeck] = new Card(names[j],suites[i]);
                placeInDeck = placeInDeck + 1;
            }
        }

        for (int i = 0; i < gameDeck.length; i = i + 1){
            int randomIndex = (int)(Math.random() * gameDeck.length);
            Card temp = gameDeck[i];
            gameDeck[i] = gameDeck[randomIndex];
            gameDeck[randomIndex] = temp;
        }

        return gameDeck;


    }

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);

        //draw the images
        // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)



        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }














    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();  //move all the game objects
            render();  // paint the graphics
            pause(10); // sleep for 10 ms
        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename){
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        canvas.addKeyListener(this);
        System.out.println("DONE graphic setup");
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        System.out.println(key);

        if(key == 72 && gameOver == false) {// pressed h
            player.hit(deck[deckIndex]);
            deckIndex++;
            System.out.println("Player hit");
            player.printInfo();

            if(player.getHandValue() > 21){ // AFTER HIT, CHECK IF THEY BUSTED.
                System.out.println("Player busted");
                gameOver = true;
            }
            else{
                System.out.println("Hand value: " + player.getHandValue());
            }

        }

        if (key == 83) { // pressed s
            System.out.println("Player stands");
            player.printInfo();

            while (dealer.getHandValue() < 17 || dealer.getHandValue() < player.getHandValue()) {
                dealer.hit(deck[deckIndex]);
                deckIndex++;
                System.out.println("Dealer hit");
                dealer.printInfo();
            }

            if(dealer.getHandValue() > 21){
                System.out.println("Dealer busted. You win");
            }
            else{
                System.out.println("Dealer hand value: " + dealer.getHandValue());
            }
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}

