/**
 * Sealed Classes:
 * - A sealed class restricts which classes are allowed to extend it.
 *
 * - Normally:
 *      class Animal { }
 *      class Dog extends Animal { }
 * - Any accessible class can potentially extend Animal.
 *
 * - With a sealed class, we explicitly define the permitted subclasses:
 * - Example: 
 *   - sealed class Animal permits Dog, Cat { }
 *   - Now only Dog and Cat are allowed to extend Animal.
 */

/**
 * Sealed Class:
 * 1. sealed is used to restrict inheritance.
 * 2. permits specifies the classes that are allowed to extend the sealed class.
 * 3. Animal
 *    |--> Dog
 *    |--> Cat
*/
sealed class Animal permits Dog, Cat { }


/**
 * Another subclass: 
 * - Result - Compilation Error
 */

class Horse extends Animal {  }



/**
 * Subclasses of a Sealed Class:
 * - Every permitted subclass must explicity choose one of these:
 * 
 *   a. final: 
 *      - stops inheritance completely
 *      - Example: 
 *        - final class Dog extends Animal { }
 *        - Nothing can extend Dog
 * 
 *   b. sealed:
 *      - Continues the restricted inheritance hierarchy.
 *      - Example:
 *        - sealed class Cat extends Animal permits PersianCat { }
 *        - Animal -> Cat -> PersianCat
 * 
 *   c. non-sealed:
 *      - Removes the inheritance restriction for that branch.
 *      - Example:
 *        - non-sealed class Dog extends Animal { }
 *        - Now other classes can extend Dog.
 *        - Animal -> Dog -> Any subclass
 * 
 *          Animal
 *            |
 *        +--------------------+ 
 *        |                    | 
 *        V                    V
 *       Dog                  Cat
 *      final              non-sealed
 *                             |
 *                             V
 *                         PersianCat
*/

sealed class Animal permits Dog, Cat { }

final class Dog extends Animal { }

non-sealed class Cat extends Animal { }

class PersianCat extends Cat { }



/**
 * Why use sealed classes?
 * - Sealed classes are useful when you want to define a controlled class hierarchy.
 * - For example:
 *   - sealed interface Payment {
 *         permits CreditCard, UPI, Cash { }
 *     }
 *   - You know exactly which types can represent a Payment.
 * 
 * - This is especially useful for:
 *   - Domain models
 *   - State machines
 *   - API response types
 *   - Payment types
 *   - ASTs
*/

sealed interface Payment permits CreditCard, UPI, Cash { }



/**
 * Sealed Classes + Pattern Matching
 * - Sealed classes work especially well with pattern matching because the compiler
 *   knows the possible subclasses.
*/

sealed interface PaymentType permits Card, UPIType { }

final class Card implements PaymentType { }
final class UPIType implements PaymentType { }

class PaymentProcessor {
    void process(PaymentType payment) {
        if (payment instanceof Card card) {
            System.out.println("Card Payment");

        } else if (payment instanceof UPIType upi) {
            System.out.println("UPI Payment");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new Card());
        processor.process(new UPIType());
    }
}