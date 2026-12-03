package work;

import bank.Account;

import java.util.Scanner;

public class Hustle extends Work {

    protected static void start(Scanner sc) {

        System.out.println("How many hours?");
        int hours=sc.nextInt();

        if (hours<=0) {
            System.out.println("The hours must be higher than 0.");
            return;
        }

        double money=0;

        for (int i=hours;i>0;i--){

            money=money+Math.random()*10+2;

        }

        System.out.printf("You hustled and got %.2f€%n",money);

        Account.getTest().setBalance(Account.getTest().getBalance()+money);
        System.out.printf("Account: %.2f€%n",Account.getTest().getBalance());

    }

    @Override
    public String toString() {
        return super.toString()+"hustling...";
    }

}