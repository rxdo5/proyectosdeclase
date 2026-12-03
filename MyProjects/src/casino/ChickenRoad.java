package casino;

import java.util.Scanner;

public class ChickenRoad extends Games {

    public static void play(double sessionBalance, double bet, Scanner sc) {

    }

    public static void start(double sessionBalance, Scanner sc) {

        double bet = setBet(sessionBalance, sc);

        if (bet == 0) {
            return;
        }

        play(sessionBalance, bet, sc);

    }
}