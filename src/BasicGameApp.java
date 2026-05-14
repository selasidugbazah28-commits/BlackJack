//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BasicGameApp implements Runnable, KeyListener {

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;


    Card tempcard;
    public Card[] deck;
    public Player user;
    public Player dealer;
    boolean stand;
    public int indexOfDeck = 0;
    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //


    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor
        setUpGraphics();

        //variable and objects
        //create (construct) the objects needed for the game
        deck = getShuffledDeck();

        user = new Player(dealCard(), dealCard());
        System.out.println("Player Hand:");
        user.printInfo();
        System.out.println("-----");

        dealer = new Player(dealCard(), dealCard());
        System.out.println("Dealer Hand:");
        dealer.Hand[0].printInfo();
        System.out.println("----");


    }

    // end BasicGameApp constructor

    public Card[] getShuffledDeck() {
        String[] suit = {"Hearts", "Clubs", "Diamonds", "Spades"};
        String[] name = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
        Card[] gameDeck = new Card[52];
        int placeindeck = 0;

        for (int i = 0; i < suit.length; i++) {
            for (int a = 0; a < name.length; a++) {
                gameDeck[placeindeck] = new Card(suit[i], name[a]);
                placeindeck++;
            }
        }

        Card tempcard;
        for (int i = 0; i < gameDeck.length; i++) {
            int randomNum = (int) (Math.random() * gameDeck.length);
            tempcard = gameDeck[i];
            gameDeck[i] = gameDeck[randomNum];
            gameDeck[randomNum] = tempcard;
        }

        return gameDeck;
    }

    public Card dealCard() {
        Card card = deck[indexOfDeck];
        indexOfDeck++;
        return card;

    }


        public void moveThings () {
            //call the move() code for each object  -

        }

        //Paints things on the screen using bufferStrategy
        private void render () {
            Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
            g.clearRect(0, 0, WIDTH, HEIGHT);

            g.setColor(new Color(0, 100, 0));
            g.fillRect(0, 0, WIDTH, HEIGHT);
           // for (int i = 0; i < user.handSize; i++) {
           //     g.drawImage(user.Hand[i].image, 100 + (i * 120), 400, 100, 150, null);
         //   }
            //draw the images
            // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)
            for (int i = 0; i < user.handSize; i++) {
                g.setColor(Color.WHITE);
                g.fillRect(100 + (i * 120), 450, 100, 150);
                g.setColor(Color.BLACK);
                g.drawString(user.Hand[i].name, 110 + (i * 120), 470);
                g.drawString(user.Hand[i].suit, 110 + (i * 120), 490);
            }
            for (int i = 0; i < dealer.handSize; i++) {
                g.setColor(Color.WHITE);
                g.fillRect(100 + (i * 120), 150, 100, 150);
                g.setColor(Color.BLACK);
            if (dealer.handSize ==2 && dealer.getHandValue() ==21 ) {
                    g.drawString(dealer.Hand[i].name, 110 + (i * 120), 170);
                    g.drawString(dealer.Hand[i].suit, 110 + (i * 120), 190);
                    g.drawString("Dealer's total: " + dealer.getHandValue(), 100, 140);
                }
               else if (dealer.handSize == 2) {
                    g.drawString(dealer.Hand[0].name, 110 , 170);
                    g.drawString(dealer.Hand[0].suit, 110 , 190);
                   g.drawString("Dealer's total: " + dealer.getDealerValue(), 100, 140);
                }  else  {
                    g.drawString(dealer.Hand[i].name, 110 + (i * 120), 170);
                    g.drawString(dealer.Hand[i].suit, 110 + (i * 120), 190);
                    g.drawString("Dealer's total: " + dealer.getHandValue(), 100, 140);
                }

                g.setColor(Color.WHITE);
                g.drawString("Your total: " + user.getHandValue(), 100, 440);
            }


            if (user.getHandValue() > 21) {
                g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                g.drawString("YOU LOSE", 500, 300);
            }
              else if (user.getHandValue() == 21 && user.handSize == 2){
                    g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                    g.drawString("BLACKJACK",500,300);

            }
            else if (dealer.getHandValue() == 21 && dealer.handSize == 2) {
                g.setFont(new Font("Comic Sans", Font.BOLD, 45));
                g.drawString("DEALER'S BLACKJACK", 450, 300);

            }
            else if (user.getHandValue() == 21) {
                g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                g.drawString("YOU WIN", 500, 300);
            }
            else if (dealer.getHandValue() > 21) {
                g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                g.drawString("YOU WIN",500,300);
            }
            else if (dealer.getHandValue() > user.getHandValue() && stand==true) {
                g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                g.drawString("DEALER WINS", 600, 400);
            } else if (user.getHandValue() > dealer.getHandValue()&& stand==true) {
                g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                g.drawString("YOU WIN", 500,300);
            } else if (user.getHandValue() == dealer.getHandValue()&& stand==true)  {
                g.setFont(new Font("Comic Sans", Font.BOLD, 50));
                g.drawString("PUSH",500,300);
            }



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
        public static void main (String[]args){
            BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
            new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
        }

        // main thread
        // this is the code that plays the game after you set things up
        public void run () {
            //for the moment we will loop things forever.
            while (true) {
                moveThings();  //move all the game objects
                render();  // paint the graphics
                pause(10); // sleep for 10 ms
            }
        }

        //Pauses or sleeps the computer for the amount specified in milliseconds
        public void pause ( int time ){
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
            }
        }

        private Image getImage (String filename){
            return Toolkit.getDefaultToolkit().getImage(filename);
        }

        //Graphics setup method
        private void setUpGraphics () {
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
            System.out.println("DONE graphic setup");
            canvas.addKeyListener(this);

        }

        @Override
        public void keyTyped (KeyEvent e){

        }

        @Override
        public void keyPressed (KeyEvent e) {

            int key = e.getKeyCode();

            if (key == 72 && user.getHandValue() < 21 && stand ==false && dealer.getHandValue() < 21) {
                System.out.println("You Hit");
                user.hit(dealCard());
                user.printInfo();
                System.out.println("Total: " + user.getHandValue());

                if (user.getHandValue() > 21) {
                    System.out.println("You Lose");
                }
                if (user.getHandValue() == 21) {
                    System.out.println("BlackJack. You win");
                }
                System.out.println("---------");
            }

            if (key == 83&& user.getHandValue() < 21 && stand ==false) {
                // stand
                System.out.println("You Chose Stand");
                stand = true;
                if (dealer.getHandValue() < 17) {
                    pause(8);
                    dealer.hit(dealCard());
                }
                if (dealer.getHandValue() < 17) {
                    pause(8);
                    dealer.hit(dealCard());
                }
                if (dealer.getHandValue() < 17) {
                    dealer.hit(dealCard());
                }
                if (dealer.getHandValue() < 17) {
                    dealer.hit(dealCard());
                }
                System.out.println("Dealer Hand:");
                dealer.printInfo();
                System.out.println("Dealer Total:" + dealer.getHandValue());
                System.out.println("-----");

                if (user.getHandValue() > 21) {
                    System.out.println("You lost");
                } else if (dealer.getHandValue() > 21) {
                    System.out.println("You win");
                } else if (dealer.getHandValue() > user.getHandValue()) {
                    System.out.println("Dealer wins");
                } else if (user.getHandValue() > dealer.getHandValue()) {
                    System.out.println("You win");
                } else {
                    System.out.println("Push");
                }

            }
            // r: restart.
            if(key == 82){
                stand = false;
                deck = getShuffledDeck();
                indexOfDeck = 0;

                user = new Player(dealCard(), dealCard());
                System.out.println("Player Hand:");
                user.printInfo();
                System.out.println("-----");

                dealer = new Player(dealCard(), dealCard());
                System.out.println("Dealer Hand:");
                dealer.Hand[0].printInfo();
                System.out.println("----");
            }

        }
        @Override
        public void keyReleased (KeyEvent e){

        }


//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
    }
