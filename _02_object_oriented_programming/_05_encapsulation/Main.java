/**
 * Encapsulation:
 * - It is the practice of bundling the data and the methods that operate on that data
 *   inside a class while restricting direct access to the internal state.
 * 
 * Data Hiding:
 * - Use private fields to prevent direct access from outside the class.
 * - Ex: Bank Account - prevent invalid balance
 *   - double balance = 1000;
 *   - balance = -5000;
 * 
 * Example: Bank Account
 * - Without encapsulation, anyone can directly modify the balance.
 * - Example: balance = -5000 (Invalid balance)
 * - Encapsulation prevents direct modification and allows
 *   balance changes only through controlled methods.
 */

class BankAccount {

    /* Step 1: Make balance private to prevent direct access */
    private double balance;

    /* Step 2: getBalance() - Getter to read balance */
    public double getBalance() {
        return balance;
    }

    /* Step-3: Setter - Deposit money only if amount is positive */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    /**
     * Step-3: Setter
     * - Withdraw money only if amount is positive and 
     *   does not exceed the available balance 
     */
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

public class Main {
    public static void main(String[] args) {

        /* Problem: Anyone could directly modify the balance */
        // BankAccount account = new BankAccount();
        // account.balance = 1000;
        // account.balance = -5000;
        // System.out.println(account.balance);

        /* Solution: Access and modify balance through methods */
        BankAccount account = new BankAccount();

        account.deposit(3000);
        account.withdraw(300);

        /* Read balance using getter */
        System.out.println(account.getBalance()); // Output: 2700.0
    }
}