package casino;

import bank.Account;

import java.util.Scanner;

public class Roulette extends Games {

    public static void start(double sessionBalance, Scanner sc) {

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

                System.out.println("""
                        *====== PICK COLOR ======*
                        * 1. Red (x2)            *
                        * 2. Black (x2)          *
                        * 3. Green (x36)         *
                        *========================*
                        """);

                int color = sc.nextInt();

                if (color < 1 || color > 3) {
                    System.out.println("Invalid option.");
                } else {

                    // Reserve the bet
                    sessionBalance = sessionBalance - bet;

                    int result = spin();

                    switch (result) {
                        case 1 -> System.out.println("The ball landed on red.");
                        case 2 -> System.out.println("The ball landed on black.");
                        default -> System.out.println("The ball landed on green.");
                    } // close switch

                    if (color == result) {

                        double prize = bet * 2;

                        if (color == 3) {
                            prize = bet * 36;
                        }

                        System.out.printf("You win %.2f€!%n", prize);
                        sessionBalance = sessionBalance + prize;

                    } else {
                        System.out.println("You lose!");
                    }
                }

            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // 1 = red, 2 = black, 3 = green (the 0)
    private static int spin() {

        double ball = Math.random();

        if (ball < 18.0 / 37) {
            return 1;
        } else if (ball < 36.0 / 37) {
            return 2;
        } else {
            return 3;
        }
    }

}
