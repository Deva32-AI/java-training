package atm;

import java.util.Scanner;

class dis {
    dis() {
        System.out.println("============================================");
        System.out.println("                  DD Bank");
        System.out.println("============================================");
        System.out.println();
        System.out.println("           Welcome to DD Bank");
        System.out.println();
        System.out.println("============================================");
        System.out.println("Please insert your card...");
        System.out.println();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Card Inserted Successfully!");
        System.out.println();
        System.out.println("           WELCOME Deva Dharshini!");
        System.out.println();
    }
}

class pin {
    private int s_pin = 2304;

    void display() {
        System.out.println("============================================");
        System.out.println("                  ATM System");
        System.out.println("============================================");
        System.out.println();
    }

    boolean checkpin(int e_pin) {
        return s_pin == e_pin;
    }
}

class menu {
    menu() {
        System.out.println("============================================");
        System.out.println("                  Choose");
        System.out.println("============================================");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Mini Statement");
        System.out.println("5. Exit");
    }
}

class checkbalance {
    private int bal = 10000;
    String statement = "";

    void cb() {
        System.out.println("============================================");
        System.out.println("               Check Balance");
        System.out.println("============================================");
        System.out.println("Available Balance : " + bal);
        System.out.println("============================================");
    }

    int dep(int amt) {
        if (amt > 0) {
            bal += amt;
            statement += "\nDeposited : " + amt;
        } else {
            System.out.println("Invalid Amount!");
        }
        return bal;
    }

    int withdraw(int amt) {
        if (amt <= 0) {
            System.out.println("Invalid Amount!");
        } else if (amt > bal) {
            System.out.println("Insufficient Balance!");
        } else {
            bal -= amt;
            statement += "\nWithdrawn : " + amt;
            System.out.println("Please collect your cash...");
        }
        return bal;
    }

    void miniStatement() {
        System.out.println("============================================");
        System.out.println("              MINI STATEMENT");
        System.out.println("============================================");

        if (statement.equals("")) {
            System.out.println("No Transactions Yet!");
        } else {
            System.out.println(statement);
        }

        System.out.println();
        System.out.println("Available Balance : " + bal);
        System.out.println("============================================");
    }
}

public class ATM {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        new dis();

        pin obj2 = new pin();
        obj2.display();

        int attempt = 3;

        while (attempt > 0) {

            System.out.print("Enter Pin: ");

            try {
                int enteredPin = scan.nextInt();

                if (obj2.checkpin(enteredPin)) {
                    System.out.println();
                    System.out.println("            Login Successful");
                    break;
                } else {
                    attempt--;
                    System.out.println("Incorrect Pin!");
                    System.out.println("Attempts Left: " + attempt);
                    System.out.println();
                }

            } catch (Exception e) {
                System.out.println("Enter valid input!");
                scan.next();
            }
        }

        if (attempt == 0) {
            System.out.println("Card Blocked for 24 Hours!");
            return;
        }

        checkbalance obj4 = new checkbalance();

        char c = 'y';

        while (c == 'y' || c == 'Y') {

            new menu();

            System.out.print("Enter your Choice: ");

            int ch;

            try {
                ch = scan.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                scan.next();
                continue;
            }

            switch (ch) {

                case 1:
                    obj4.cb();
                    break;

                case 2:
                    System.out.println("============================================");
                    System.out.println("                  Deposit");
                    System.out.println("============================================");
                    System.out.print("Enter Amount: ");
                    int damt = scan.nextInt();
                    obj4.dep(damt);
                    System.out.println("Deposit Successful!");
                    obj4.cb();
                    break;

                case 3:
                    System.out.println("============================================");
                    System.out.println("                 Withdraw");
                    System.out.println("============================================");
                    System.out.print("Enter Amount: ");
                    int wamt = scan.nextInt();
                    obj4.withdraw(wamt);
                    obj4.cb();
                    break;

                case 4:
                    obj4.miniStatement();
                    break;

                case 5:
                    System.out.println();
                    System.out.println("============================================");
                    System.out.println("Thank You For Using DD Bank ATM");
                    System.out.println("Please Collect Your Card");
                    System.out.println("Visit Again!");
                    System.out.println("============================================");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }

            System.out.print("Do you want to continue (Y/N): ");
            c = scan.next().charAt(0);
            System.out.println();
        }

        System.out.println();
        System.out.println("============================================");
        System.out.println("Thank You For Using DD Bank ATM");
        System.out.println("Please Collect Your Card");
        System.out.println("============================================");

        scan.close();
    }
}