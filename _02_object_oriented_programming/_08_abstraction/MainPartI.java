/**
 * Abstraction:
 * - The abstract keyword in Java is used when we want to create a base class
 *   or method whose complete implementation is left for child classes.
 * - abstract means incomplete by design.
*/

/**
 * 1. What is Abstraction?
 *    - Abstraction means hiding unnecessary implementation details and showing only
 *      the essential functionality to the user.
 *    - Abstraction focuses on what something does instead of how it does.
 *    - Real-life example: 
 *      - A "Animal" is a general idea. 
 *      - You never see just an "Animal" in real life. 
 *      - You always see a Dog, a Cat, a Cow, etc.
*/


/**
 * 2. Why do we need Abstraction?
 *    - Without abstraction, the user of a class would need to understand many 
 *      internal implementation details.
 * 
 *      a. Without Abstraction:
 *         User -> Database -> Validation -> Network -> Business Logic
 *  
 *      b. With Abstraction:
 *         User -> login()
 * 
 *    - User only needs to know WHAT a method does, not HOW it works.
*/


/**
 * 3. Abstract Class:
 *    - An abstract class says WHAT should exist.
 *    - The child classes decide HOW it works (their own implementation).
 *      Ex: abstract class Animal { }
 *    - We CANNOT create an object of an abstract class:
 *      Ex: Animal animal = new Animal();   // ERROR
 *
 *    Why? 
 *    - Because an abstract class is only a general idea, not a complete object.
 *    - Dog and Cat are complete classes, so we CAN create their objects:
 *    - Ex: Dog dog = new Dog();
*/

/**
 * 4. What is Abstract Method?
 *    - An abstract method has NO body. 
 *    - It has only the method name.
 *    - It ends with a semicolon ; instead of curly braces { }.
 *
 *        abstract class Animal {
 *            abstract void sound();
 *        }
 *
 *    - Every child class MUST write the body of this method,
 *      otherwise Java gives a compile error.
 *
 *        class Dog extends Animal {
 *            @Override
 *            void sound() {
 *                System.out.println("Dog barks");
 *            }
 *        }
*/

/**
 * 5. Why use Abstract Methods?
 *    - Every Animal makes a sound, but each makes a different sound.
 *      - Dog  -> Bark
 *      - Cat  -> Meow
 *      - Lion -> Roar
 *
 *    - Abstract Method defines a common rule without implementation.
 *    - Child classes MUST provide their own implementation.
 *    - Ensures consistency and supports Runtime Polymorphism.
*/

/**
 * 6. Important points
 *    - A class that has an abstract method must also be declared abstract.
 *    - We cannot create an object of an abstract class,
 *      but we CAN use it as a variable type:
 *
 *        Animal a1 = new Dog();    ==> OK (this is Polymorphism)
 *
 *    - Abstraction + Polymorphism work together:
 *      Animal (abstract) decides the rule, Dog and Cat follow it
 *      in their own way.
 *
 *    Expected Output:
 *       Dog barks
 *       Cat meows
 *       Animal sleeps
 *       Animal sleeps
*/

/**
 * 7. Normal Method inside an Abstract Class
 *    - An abstract class can have normal methods (with a body) too.
 *    - It can have both:
 *      - abstract methods -> no body, children MUST write it
 *      - normal methods   -> has a body, children get it automatically
 *
 *        abstract class Animal {
 *            abstract void sound();      // abstract method (no body)
 *
 *            void sleep() {              // normal method (has body)
 *                System.out.println("Animal sleeps");
 *            }
 *        }
 *
 *    - Dog and Cat do NOT need to write sleep(). They inherit it.
 *    - If a child wants different behavior, it can override sleep().
 *
 *    When to use which?
 *    - Behavior is the SAME for all children      -> normal method
 *      Ex: every animal sleeps in the same way.
 *    - Behavior is DIFFERENT for each child       -> abstract method
 *      Ex: every animal makes a different sound.
 */


/* Abstract class: only the idea, "every animal must make a sound". */
abstract class Animal {

    /* abstract method: no body, children will write it */
    abstract void sound();

    /* normal method: has a body, children get it automatically */
    void sleep() {
        System.out.println("Animal sleeps");
    }

}


/* Dog gives its own body to sound(). */
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}


/* Cat gives its own body to sound(). */
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class MainPartI {
    public static void main(String[] args) {

        /**
         * PART 1: Cannot create an object of an abstract class
        */
        // Animal animal = new Animal();   // ERROR: Animal is abstract


        /**
         * PART 2: Child objects can be created and held by the parent type
         */
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        /**
         * PART 3: Each child runs its own version of sound()
        */
        a1.sound(); // Dog barks
        a2.sound(); // Cat meows

        /**
         * PART 4: Normal method of the abstract class
         * - Dog and Cat did not write sleep(), but they can still use it.
         */
        a1.sleep(); // Animal sleeps
        a2.sleep(); // Animal sleeps
    }
}