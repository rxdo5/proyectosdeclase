package casino;

import bank.Account;

import java.util.Scanner;
import static java.lang.String.valueOf;

public class Blackjack extends Games {

    private static byte hand;
    private static byte softAces; // Aces currently counted as 11 in the hand

    protected static void start(double sessionBalance,Scanner sc){

        double bet = setBet(sessionBalance, sc);

        if (bet == -1) {

            // Return the session balance to the account
            Account.getTest().setBalance(
                    Account.getTest().getBalance() + sessionBalance
            );

            return;
        }

        play(sessionBalance, bet, sc);

    }

    public static void play(double sessionBalance, double bet, Scanner sc) {

        while (true) {

            System.out.printf(
                    """
                            Current bet:         %.2f€
                            Session balance:     %.2f€%n""",
                    bet, sessionBalance
            );

            System.out.println("Press 1 to play or 0 to exit.");

            int option = sc.nextInt();

            if (option == 0) {

                // Return remaining money to the account
                Account.getTest().setBalance(
                        Account.getTest().getBalance() + sessionBalance
                );

                System.out.println("Session finished!");
                return;

            } else if (option == 1) {

                if (sessionBalance < bet) {

                    System.out.println("Insufficient session balance!");

                    Account.getTest().setBalance(
                            Account.getTest().getBalance() + sessionBalance
                    );

                    System.out.println("Session finished!");
                    return;
                }

                // Reserve the bet
                sessionBalance = sessionBalance - bet;

                // The round returns the money that goes back to the session balance
                sessionBalance = sessionBalance + round(bet, sc);

            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // Plays one hand. Returns 0 if you lose, the bet if it's a draw and the bet x2 if you win.
    private static double round(double bet, Scanner sc) {

        setHand((byte)0);
        softAces=0;

        System.out.println("{ * * Dealer Hit * * }");

        System.out.print("  - ");
        hit();
        System.out.print("  - ");
        hit();

        // The dealer keeps hitting until reaching 16
        while (getHand()<16) {
            System.out.print("  - ");
            hit();
        }

        showHand();

        byte dealerHand=getHand();
        setHand((byte)0);
        softAces=0;

        System.out.println("\n[ * * First Hand * * ]");

        System.out.print("  - ");
        hit();
        System.out.print("  - ");
        hit();

        //setHand((byte)21);

        showHand();

        boolean flag=true;

        while (getHand()<21&&flag) {

            System.out.println("\nPress 1 to hit or 0 to stand.");
            int option = sc.nextInt();

            switch (option){
                case 0 -> flag=false;
                case 1 -> {
                    System.out.print("  - ");
                    hit();
                    showHand();
                }
                default -> System.out.println("Invalid option.");
            }

        }

        double prize;

        if (hand>21){
            System.out.println("You went over 21!");
            System.out.println("You lose!");
            prize = 0;
        } else if (dealerHand>21) {
            System.out.println("The dealer went over 21!");
            prize = bet * 2;
            System.out.printf("You win %.2f€!%n", prize);
        } else if (hand>dealerHand){
            prize = bet * 2;
            System.out.printf("You win %.2f€!%n", prize);
        } else if (hand==dealerHand) {
            System.out.println("It's a draw.");
            prize = bet;
        } else {
            System.out.println("You lose!");
            prize = 0;
        }

        System.out.println();

        return prize;

    }

    private static void hit(){

        byte card=(byte)(Math.random()*13+1);

        System.out.println(toText(card));

        // If the hand goes over 21 an Ace counted as 11 is counted as 1 instead
        if (getHand()>21&&softAces>0) {
            setHand((byte)(getHand() - 10));
            softAces--;
        }

    }

    private static String toText(byte card) {

        String number;
        String symbol;

        switch (card) {
            case 1 -> {
                number = "ACE";

                if (getHand() <= 10) {
                    setHand((byte)(getHand() + 11));
                    softAces++;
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