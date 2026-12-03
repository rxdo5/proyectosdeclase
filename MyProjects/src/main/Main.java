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
                * 3. Work                *
                * 4. Exit                *
                *========================*
                """);

    }

    private static void selectOption(int option, Scanner sc){

            switch (option) {
                case 1 -> Account.showLoginMenu(sc);
                case 2 -> casino.Menu.showMenu(sc);
                case 3 -> {

                    if (Account.getTest()!=null){

                        work.Menu.showMenu(sc);

                    } else System.out.println("No existing account. Register first.");

                }
                case 4 -> {
                    System.out.println("Thanks; come again soon!");
                    System.exit(0);
                }
                default -> System.out.println("\nInvalid option.\n");
            } // close switch

    } // close selectOption();

} // close class
