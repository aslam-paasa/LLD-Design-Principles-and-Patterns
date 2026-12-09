/**
 * Interface:
 *    - An interface defines a contract.
 *    - It specifies what behaviors an implementing class must provide.
 *    - It defines WHAT should happen, while the implementing class
 *      decides HOW it happens.
 *
 *    1. Interface Variables:
 *       - Variables are implicitly public, static and final.
 *       - They act as constants.
 *
 *    2. Abstract Methods:
 *       - Define behaviors that implementing classes must provide.
 *       - Implicitly public and abstract.
 *
 *    3. Default Methods:
 *       - Have a method body inside the interface.
 *       - Implementing classes inherit them and can override them.
 *
 *    4. Static Methods:
 *       - Belong to the interface itself.
 *       - Called using the interface name.
 *
 *    5. Private Methods:
 *       - Used internally to share common logic between interface methods.
 *       - Cannot be accessed or overridden by implementing classes.
 * 
 *    6. Multiple Interfaces:
 *       - A class can implement multiple interfaces.
 *       - It must implement all their abstract methods.
 */


/**
 * Interface-1: Payment
*/
interface Payment {

    /* a. Interface constant */
    double PLATFORM_FEE = 2.0;

    /* b. Abstract method */
    void pay(double amount);

    /* c. Default method */
    default void generateReceipt(double amount) {
        logTransaction(amount);
        System.out.println("Receipt generated for Rs." + amount);
    }

    /* d. Static method */
    static void paymentInfo() {
        System.out.println("Payment System supports multiple payment methods");
    }

    /* e. Private method */
    private void logTransaction(double amount) {
        System.out.println("Logging transaction of Rs." + amount);
    }
}


/**
 * Interface-2: Refundable
*/
interface Refundable {
    void refund(double amount);

    defaut void status() {
        System.out.println("Refund supported");
    }
}



class UPI implements Payment, Refundable {

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund Rs." + amount + " to UPI");
        
    }

}


class Card implements Payment, Refundable {

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund Rs." + amount + " to Card");
        
    }

    @Override
    public void generateReceipt(double amount) {
        System.out.println("Card receipt generated for Rs." + amount);
    }

}


public class Main {
    public static void main(String[] args) {

        /**
         * 1. Runtime Polymorphism
         *    - Payment reference can hold different implementations.
         *    - The actual object's method is executed.
         */
        Payment payment = new UPI();
        payment.pay(1000);
    
    
        /**
         * 2. Default Method
         *    - Inherited from the Payment interface.
         *    - Can be called without overriding.
         */
        payment.generateReceipt(1000);
    
    
        /**
         * 3. Static Interface Method
         *    - Belongs to the interface itself.
         *    - Called using the interface name.
         */
        Payment.paymentInfo();
    
    
        /**
         * 4. Multiple Interface Implementation
         *    - UPI implements both Payment and Refundable.
         *    - Refundable reference can access its functionality.
         */
        Refundable refundable = new UPI();
        refundable.refund(500);
        refundable.status();
    
    
        /**
         * 5. Default Method Overriding
         *    - Card provides its own implementation of generateReceipt().
         *    - The overridden method executes at runtime.
         */
        Payment card = new Card();
        card.generateReceipt(2000);
    }
}