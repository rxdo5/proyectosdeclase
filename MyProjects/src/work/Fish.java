package work;

import bank.Account;

import java.util.Scanner;

public class Fish extends Work{

    protected static void start(Scanner sc) {

        System.out.println("How many hours?");
        int hours=sc.nextInt();

        if (hours<=0) {
            System.out.println("The hours must be higher than 0.");
            return;
        }

        int fishes=0;

        for (int i=hours;i>0;i--){

            fishes=fishes+(int)(Math.random()*4+1);

        }

        if (fishes>1){
            System.out.println("You fished and got "+fishes+" fishes.");
            System.out.println("To free them press 1; to sell them press 0.");
        } else {
            System.out.println("You only got one fish.");
            System.out.println("To free him press 1; to sell him press 0.");
        }

        switch (sc.nextInt()){
            case 1 -> System.out.println("You've freed the fishes!!");
            case 0 -> {

                double money=fishes*(Math.random()*8+1);

                System.out.printf("You sold them and got %.2f€%n",money);

                Account.getTest().setBalance(Account.getTest().getBalance()+money);
                System.out.printf("Account: %.2f€%n",Account.getTest().getBalance());

            }
            default -> System.out.println("Invalid option.");
        }

    }

    @Override
    public String toString() {
        return super.toString()+"fishing...";
    }
}