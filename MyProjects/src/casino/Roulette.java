package casino;

import java.util.Scanner;

public class Roulette extends Games {

    public static void start(double sessionBalance, Scanner sc) {

        double bet = setBet(sessionBalance, sc);

        if (bet == -1) {
            return;
        }

        play(sessionBalance, bet, sc);

    }

    public static void play(double sessionBalance, double bet, Scanner sc) {

    }

}