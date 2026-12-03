package casino;

import java.util.Scanner;

public abstract class Games {

    public static double setBet(double sessionBalance, Scanner sc) {

        System.out.println("Place your bet (or -1 to quit):");
        double bet = sc.nextDouble();

        while (bet > sessionBalance || bet <= 0) {

            if (bet == -1) {
                return -1;
            }

            if (bet < 0) {
                System.out.println("Your bet is below 0. Try again or press -1 to quit.");
            } else if (bet == 0) {
                System.out.println("Your bet must be higher than 0. Try again or press -1 to quit.");
            } else {
                System.out.println("Your bet is higher than your session balance. Try again or press -1 to quit.");
            }

            bet = sc.nextDouble();
        }

        return bet;
    }

}