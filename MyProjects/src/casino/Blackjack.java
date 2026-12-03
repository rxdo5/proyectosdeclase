package casino;

import java.util.Scanner;
import static java.lang.String.valueOf;

public class Blackjack extends Games {

    private static byte hand;

    protected static void start(double sessionBalance,Scanner sc){

        System.out.println("{ * * Dealer Hit * * }");

        System.out.print("  - ");
        hit();
        System.out.print("  - ");
        hit();
        showHand();

        byte dealerHand=getHand();
        setHand((byte)0);

        System.out.println("\n[ * * First Hand * * ]");

        System.out.print("  - ");
        hit();
        System.out.print("  - ");
        hit();

        //setHand((byte)21);

        showHand();

        if (getHand()!=21){
            System.out.println("Press 1 to hit or 0 to stand.");
            int option=sc.nextInt(sc);
        } else if (hand>dealerHand){
            System.out.println("You win!");
        } else if (hand==dealerHand) {
            System.out.println("It's a draw.");
        } else {
            System.out.println("You lose!");
        }

    }

    private static void hit(){

        byte card=(byte)(Math.random()*13+1);

        System.out.println(toText(card));

    }

    private static String toText(byte card) {

        String number;
        String symbol;

        switch (card) {
            case 1 -> {
                number = "AS";

                if (getHand() <= 10) {
                    setHand((byte)(getHand() + 11));
                } else {
                    setHand((byte)(getHand() + 1));
                }
            }
            case 2 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 3 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 4 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 5 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 6 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 7 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 8 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 9 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 10 -> {
                number = valueOf(card);
                setHand((byte)(getHand() + card));
            }
            case 11 -> {
                number = "J";
                setHand((byte)(getHand() + 10));
            }
            case 12 -> {
                number = "Q";
                setHand((byte)(getHand() + 10));
            }
            case 13 -> {
                number = "K";
                setHand((byte)(getHand() + 10));
            }
            default -> {
                number = "Error";
                System.out.println("Error, contact support.");
                System.exit(1);
            }
        }

        switch ((int)(Math.random()*4+1)) {
            case 1 -> symbol = "Clubs";
            case 2 -> symbol = "Diamonds";
            case 3 -> symbol = "Hearts";
            default -> symbol = "Spades";
        }

        return number + " of " + symbol;

    }

    private static void showHand() {

        if (getHand() == 21) {
            System.out.println("[ * * BLACK JACK * * ]");
        } else if (getHand() < 10) {
            System.out.println("[ * * Total:  0" + getHand() + " * * ]");
        } else {
            System.out.println("[ * * Total:  " + getHand() + " * * ]");
        }

    }
    public static byte getHand() {
            return hand;
    }

    public static void setHand(byte hand) {

        if (hand>=0&&hand<=32){
            Blackjack.hand = hand;
        }

    }
}
