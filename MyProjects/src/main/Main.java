package main;

import bank.Account;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc=new Scanner(System.in);) {

            while (true) {

                showMenu();

                selectOption(sc.nextInt(),sc);

            }

        }

    }

    private static void showMenu(){

        System.out.println("""
                
                *========= MENÚ =========*
                * 1. Banking access      *
                * 2. Play casino         *
                * 3. Exit                *
                *========================*
                """);

    }

    private static void selectOption(int option, Scanner sc){

            switch (option) {
                case 1 -> Account.loginMenu(sc);
                case 2 -> casino.Menu.showMenu(sc);
                case 3 -> {
                    System.out.println("Gracias; vuelva pronto!");
                    System.exit(1);
                }
                default -> System.out.println("\nIntroduzca una opción válida...\n");
            } // close switch

    } // close selectOption();

} // close class
