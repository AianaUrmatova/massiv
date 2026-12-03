package lab12.project;

import java.util.Scanner;

public class Operations {
    Scanner sc = new Scanner(System.in);

    public boolean login(BankAccount account) {
        String enterLogin = sc.nextLine();
        String enterPassword = sc.nextLine();

        if (enterLogin.equals(account.login) && enterPassword.equals(account.password)) {
            System.out.println("Succesful");
            return true;
        } else {
            System.out.println("incorrect password or login");
            return false;
        }
    }

    public void menu(BankAccount account) {

        int choice = 0;
        while (choice != 4) {


            System.out.println("\n1-show balance");
            System.out.println("2-deposit money");
            System.out.println("3-withdraw money");
            System.out.println("4-exit");
        }

        switch (choice) {
            case 1:
                showBalance(account);
                break;
            case 2:
                deposit(account);
                break;
            case 3:
                withdraw(account);
                break;
            default:
                System.err.println("Invalidate data");
        }

    }


    private void withdraw(BankAccount account) {
        double amount = sc.nextDouble();

        if (amount > account.balance) {
            System.out.println("Not enough money");
            return;
        }


        if (amount <= account.balance) {
            account.balance -= amount;
            System.out.println("Your balance now: " + account.balance);
        } else {
            System.out.println("Invalid");
        }

        account.balance -= amount;
        showBalance(account);

    }

    private void deposit(BankAccount account) {
        showBalance(account);
        System.out.println(" How many do you want to put?: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        account.balance += amount;
        System.out.println("Your current balance: " + account.balance);
        showBalance(account);
    }

    private void showBalance(BankAccount account) {
        System.out.println("Your current balance is: " + account.balance);

    }
}


