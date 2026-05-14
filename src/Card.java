import java.awt.*;

public class Card {
       String name = "";
       String suit = "";
       int value = 0;
       Image image;

        public Card (String suitInput, String nameInput ) {
            name = nameInput;
            suit = suitInput;




            if (name == "Jack") {
                value = 10;
               // image =
            } else if (name == "Queen") {
                value = 10;

            } else if (name == "King") {
                  value = 10;

            } else if (name == "Ace") {
                value = 1;

            }


            else {
                value = Integer.parseInt(name);
            }
        }
            public void printInfo(){
                System.out.println(name + " of " + suit +" = " + value);
            }


        }

