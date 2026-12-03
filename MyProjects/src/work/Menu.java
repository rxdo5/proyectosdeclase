package work;

import bank.Account;

import java.util.Scanner;

public class Menu {

    public static void showMenu(Scanner sc){

        while (true){

            System.out.println("""
                
                *========= MENÚ =========*
                * 1. Hustle              *
                * 2. Fish                *
                * 3. ???                 *
                * 4. Go back             *
                *========================*
                """);

            int option=sc.nextInt();

            if (option==4){
                return;
            }

            selectOption(option,sc);

        }

    }

    private static void selectOption(int option,Scanner sc) {

        switch (option) {
            case 1 -> {
                System.out.println(new Hustle());
                Hustle.start(sc);
            }
            case 2 -> {
                System.out.println(new Fish());
                Fish.start(sc);
            }
            case 3 -> System.out.println("???");
            default -> System.out.println("\nInvalid option.\n");
        } // close switch

    }

}
