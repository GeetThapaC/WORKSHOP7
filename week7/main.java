package scenario;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args) {

        // create two accounts
        BankAccount a1 = new BankAccount();
        BankAccount a2 = new BankAccount();

        // give values
        a1.accountNumber = 101;
        a1.holderName = "Ram";
        a1.balance = 5000;

        a2.accountNumber = 102;
        a2.holderName = "Sita";
        a2.balance = 8000;

        // operations on first account
        a1.deposit(2000);
        a1.withdraw(1500);

        // operations on second account
        a2.deposit(3000);
        a2.withdraw(9000);  
        // display final balances
        System.out.println("Final Account Details:");
        a1.displayBalance();
        a2.displayBalance();
    }
}