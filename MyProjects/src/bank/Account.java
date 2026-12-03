package bank;

import java.util.Scanner;

public class Account {

    private static int currentId;

    private int accountId;
    private String username;
    private String password;
    private double balance;

    public Account() {
        currentId++;
    }

    private static Account test = null;

    public static void showLoginMenu(Scanner sc){

        while (true) {

            System.out.println("""
                
                *========= MENÚ =========*
                * 1. Register            *
                * 2. Login               *
                * 3. Go back             *
                *========================*
                """);

            int option = sc.nextInt();

            if (option == 3) {
                return;
            }

            selectLoginOption(option, sc);

        }

    }

    private static void selectLoginOption(int option, Scanner sc){

        switch (option) {
            case 1 -> register(sc);
            case 2 -> login(sc);
            default -> System.out.println("\nIntroduzca una opción válida...\n");
        } // close switch

    } // close selectLoginOption();

    private static void register(Scanner sc) { // Deletes test data and replaces it.

        System.out.println("Enter username:");
        String username = sc.next();

        System.out.println("Enter password:");
        String password = sc.next();

        test = new Account();
        test.setAccountId(currentId);
        test.setUsername(username);
        test.setPassword(password);
        test.setBalance(0);

        System.out.println("Account created successfully!");

    }

    private static void login(Scanner sc) { // Only to get to the menu; has to be registered before.

        if (test == null) {
            System.out.println("There are no registered accounts.");
            return;
        }

        System.out.println("Enter username:");
        String username = sc.next();

        System.out.println("Enter password:");
        String password = sc.next();

        if (test.username.equals(username) && test.password.equals(password)) {
            System.out.println("Login successful!");
            showMenu(sc);
        } else {
            System.out.println("Incorrect username or password.");
        }

    }

    private static void showMenu(Scanner sc){

        while (true) {

            System.out.println("""
                
                *========= MENÚ =========*
                * 1. Deposit money       *
                * 2. Withdraw money      *
                * 3. Check balance       *
                * 4. Go back             *
                *========================*
                """);

            int option = sc.nextInt();

            if (option == 4) {
                System.out.println("Logging out...");
                return;
            }

            selectOperation(option,sc);

        }

    }

    private static void selectOperation(int option, Scanner sc){

        switch (option) {
            case 1 -> deposit(sc);
            case 2 -> withdraw(sc);
            case 3 -> System.out.printf("Balance: %.2f$%n", test.getBalance());
            default -> System.out.println("\nIntroduzca una opción válida...\n");
        } // close switch

    } // close selectOperation();

    private static void deposit(Scanner sc) {

        System.out.println("How much?");
        double quantity = sc.nextDouble();

        if (quantity <= 0) {
            System.out.println("The amount must be higher than 0.");
            return;
        }

        test.setBalance(test.getBalance() + quantity);

        System.out.println("New balance: " + test.getBalance());

    }

    private static void withdraw(Scanner sc){

        if (test.getBalance()==0) {
            System.out.println("Insufficient balance!");
            return;
        }

        System.out.println("How much?");
        double quantity = sc.nextDouble();

        if (quantity <= 0) {
            System.out.println("The amount must be higher than 0.");
            return;
        }

        System.out.println(quantity > test.getBalance() ? "Insufficient balance!" : "Withdrawal successful!");
        test.setBalance(quantity > test.getBalance() ? test.getBalance() : test.getBalance() - quantity);

    }

    // GETTERS

    public static int getCurrentId() {
        return currentId;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public static Account getTest() {
        return test;
    }

    // SETTERS

    public static void setCurrentId(int currentId) {
        Account.currentId = currentId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBalance(double balance) {

        if (balance>=0){
            this.balance = balance;
        }

    }

    public static void setTest(Account test) {
        Account.test = test;
    }
}
