
package casino;

import bank.Account;
import java.util.Scanner;

public class ChickenRoad extends Games {

    public static void start(double sessionBalance, Scanner sc) {

        double bet = setBet(sessionBalance, sc);

        if (bet == -1) {

            // Return the session balance to the account
            Account.getTest().setBalance(
                    Account.getTest().getBalance() + sessionBalance
            );

            return;
        }

        // Reserve the initial bet
        sessionBalance = sessionBalance - bet;

        play(sessionBalance, bet, sc);
    }

    public static void play(double sessionBalance, double bet, Scanner sc) {

        double multi = 1.00;
        double nextMulti = 1.25;
        double prize = bet;

        while (true) {

            System.out.printf(
                    """
                            Current multiplier:  x%.2f
                            Next multiplier:     x%.2f
                            Current prize:       %.2f€
                            Session balance:     %.2f€%n""",
                    multi, nextMulti, prize, sessionBalance
            );

            if (multi == 1.00) {
                System.out.println("Press 1 to play or 0 to exit.");
            } else {
                System.out.println("Press 1 to continue or 0 to withdraw.");
            }

            int option = sc.nextInt();

            if (option == 0) {

                if (multi == 1.00) {

                    // Return the initial bet if the game has not started
                    if (prize == bet) {
                        sessionBalance = sessionBalance + bet;
                    }

                    // Return remaining money to the account
                    Account.getTest().setBalance(
                            Account.getTest().getBalance() + sessionBalance
                    );

                    System.out.println("Session finished!");
                    return;

                } else {

                    // Withdraw current prize
                    sessionBalance = sessionBalance + prize;

                    System.out.printf("You withdrew %.2f€!%n", prize);

                    // Reset game
                    multi = 1.00;
                    nextMulti = 1.25;
                    prize = 0.00;
                }

            } else if (option == 1) {

                // Start a new round and reserve its bet
                if (multi == 1.00 && prize == 0.00) {

                    if (sessionBalance < bet) {

                        System.out.println("Insufficient session balance!");

                        Account.getTest().setBalance(
                                Account.getTest().getBalance() + sessionBalance
                        );

                        System.out.println("Session finished!");
                        return;
                    }

                    sessionBalance = sessionBalance - bet;
                    prize = bet;
                }

                if (win()) {

                    System.out.println("You win!");

                    multi = nextMulti;
                    nextMulti = multi * 1.25;
                    prize = bet * multi;

                } else {

                    System.out.println("You lose!");

                    multi = 1.00;
                    nextMulti = 1.25;
                    prize = 0.00;
                }

            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private static boolean win() {
        return Math.random() < 0.90;
    }
}
