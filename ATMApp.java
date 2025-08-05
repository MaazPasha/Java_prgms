import java.util.Scanner;

abstract  class BankAccount {
    private int pin;
    private double balance;

    BankAccount(int pin, double balance) {
        this.pin = pin;
        this.balance = balance;
    }

    abstract  public void checkBalance(int inputPin);
    abstract public void withdraw(int inputPin, double amount) ;
    abstract public void deposit(int inputPin, double amount);
}
class Ba extends BankAccount{
    public void checkBalance(int inputPin){
        if(super.pin!=inputPin){
            System.exit(0);
        }
}
  
public class ATMApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(1234, 20000);

        System.out.print("Enter PIN: ");
        int userPin = sc.nextInt();

        account.checkBalance(userPin);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(userPin, withdrawAmount);

        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        account.deposit(userPin, depositAmount);

        account.checkBalance(userPin);
        sc.close();
    }
}
