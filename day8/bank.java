package day8;
import java.util.Scanner;

class BankAccount{
    private int balance;
    private int ATMPIN=7896;

    public void ATM(int pin){
        this.ATMPIN=pin;
    }

    public BankAccount(int initialBalance){
        this.balance=initialBalance;
    }

    public void deposit(int amount){
        balance+=amount;
    }

    public void withdraw(int amount){
        if(amount<=balance){
            balance-=amount;
        }
        else{
            System.out.println("Insufficient Balance");
        }
        
    }

    public int getBalance(){
        return balance;
    }

}

public class bank {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int initialBalance=scan.nextInt();
        int deposit=scan.nextInt();
        int withdraw=scan.nextInt();
        
        BankAccount account=new BankAccount(initialBalance);
        account.deposit(deposit);
        account.withdraw(withdraw);
         System.out.println(account.getBalance());
    }
    
}
