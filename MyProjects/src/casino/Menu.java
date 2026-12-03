package casino;

import bank.Account;

import java.util.Scanner;

public class Menu {

    public static void showMenu(Scanner sc){

        while (true) {

            System.out.println("""
                
                *========= MENÚ =========*
                * 1. Roulette            *
                * 2. Blackjack           *
                * 3. Chicken road        *
                * 4. Go back             *
                *========================*
                """);

            int option = sc.nextInt();

            if (option == 4) {
                return;
            }

            selectCasinoOption(option,sc);

        }

    }

    private static void selectCasinoOption(int option,Scanner sc){

        switch (option) {
            case 1 -> {
                double sessionBalance = selectSessionLimit(sc);
                if (sessionBalance > 0.0) {
                    Roulette.start(sessionBalance, sc);
                }
            }
            case 2 -> {
                double sessionBalance = selectSessionLimit(sc);
                if (sessionBalance > 0.0) {
                    Blackjack.start(sessionBalance,sc);
                }
            }
            case 3 -> {
                double sessionBalance = selectSessionLimit(sc);
                if (sessionBalance > 0.0) {
                    ChickenRoad.start(sessionBalance,sc);
                }
            }
            default -> System.out.println("\nIntroduzca una opción válida...\n");
        } // close switch

    } // close selectCasinoOption();

    private static double selectSessionLimit(Scanner sc){

        if (Account.getTest()==null){
            System.out.println("No existing account; login first");
            return 0.0;
        }

        System.out.println("Set session limit:");
        double sessionBalance=sc.nextDouble();

        if (sessionBalance<=0) {
            System.out.println("The session limit must be higher than 0.");
            return 0.0;
        }

        if (sessionBalance<=Account.getTest().getBalance()) {

            Account.getTest().setBalance(Account.getTest().getBalance()-sessionBalance);
            return sessionBalance;

        } else System.out.println("Insufficient balance, try again.");

        return 0.0;

    }

}
