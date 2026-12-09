/**
 * Topic: Polymorphism (Runtime Polymorphism)
 *
 * 1. Polymorphism:
 *    - Polymorphism means "Many Forms".
 *    - Same method call can behave differently depending on the actual Object.
 *    - We can write common code while different Objects provide their own behavior.
 *
 * 2. Runtime Polymorphism (Dynamic Method Dispatch):
 *    - Parent Type can hold different Child Objects.
 *    - Child classes override the same Parent method with their own implementation.
 *    - At Runtime, Java decides which overridden method to execute
 *      based on the actual Object.
 *
 * 3. Example:
 *    Animal a1 = new Dog();  -> Dog Object
 *    Animal a2 = new Cat();  -> Cat Object
 *
 *    - Animal               -> Object Variable ka Type           (the label on the box)
 *    - a1, a2               -> Object Variable ke Names
 *    - new Dog(), new Cat() -> Actual Objects create karte hain. (what is inside the box)
 *
 * 4. Why can an Animal variable hold a Dog or a Cat?
 *    - Dog and Cat both extend Animal (child classes), so:
 *      a. A Dog "is an" Animal
 *      b. A Cat "is an" Animal.
 *    - So an Animal variable can point to either of them.
 *    - And Animal Type ke through Animal ke accessible methods use kar sakte hain.
 *    - Both Dog and Cat override the sound() method.
 *
 * 5. What happens when we call sound()?
 *        a1.sound();  -> runs Dog's sound()  -> "Dog barks"
 *        a2.sound();  -> runs Cat's sound()  -> "Cat meows"
 *    - The call looks the same, but the result is different.
 *    - That is polymorphism.
 *
 * 6. Why is this useful?
 *    - We can handle many kinds of child objects using one parent type.
 *    - We write common code once, instead of writing separate code
 *      for every child class.
 *    - Example: one loop over an Animal array works for Dog, Cat,
 *      and any new animal we add later (like Cow).
 * 
 * 7. Variable Type vs Object Type
 *    Yaad rakhne wale 2 rules:
 *      Rule 1: VARIABLE ka type decide karta hai ki tum kaun se methods CALL kar sakte ho.
 *      Rule 2: OBJECT ka type decide karta hai ki method ka kaun sa version RUN hoga.
 *
 *    Example A:
 *        Animal animal = new Dog();
 *        - Sirf wahi methods call kar sakte ho jo Animal class mein hain.
 *        - Real object Dog hai, isliye Dog wala sound() run hoga.
 *
 *    Example B:
 *        Dog dog = new Dog();
 *        - Dog ke apne methods + Animal se inherit hue methods, dono call kar sakte ho.
 *
 *    Which one is recommended?
 *    - Dono galat nahi hain. Situation par depend karta hai.
 *    - Thumb rule: "Jab tak Dog-specific kaam na ho, tab tak Parent Type use karo."
 *
 *    a. Animal animal = new Dog();   => Parent Type (usually recommended)
 *        Kab use karein:
 *        - Jab tumhe sirf common methods chahiye (jaise sound()).
 *        - Jab code kisi bhi Animal ke saath chalna chahiye (Dog, Cat, Cow...).
 *        - Jab Animal[] array ya method parameter (void play(Animal a)) bana rahe ho.
 *        - Jab baad mein object badalna ho sakta hai:
 *              animal = new Cat();  // baaki code same rahega
 *        Fayda: Code flexible rehta hai aur naye Child classes add karna easy hota hai.
 *        Limitation: Sirf Animal ke methods dikhenge. Agar Dog mein koi extra
 *                    method hai (jaise fetch()), to animal.fetch() nahi chalega.
 *
 *    b. Dog dog = new Dog();         => Child Type
 *        Kab use karein:
 *        - Jab Dog ka apna method chahiye (jaise dog.fetch()).
 *        - Jab pakka pata hai ki yahan sirf Dog hi use hoga.
 *        Fayda: Dog ke saare methods access kar sakte ho.
 *        Limitation: Variable sirf Dog hold karega, Cat nahi (kam flexible).
 *
 *    Quick comparison:
 *        Need                              | Use
 *        ----------------------------------|----------------------------
 *        Only common Animal methods        | Animal animal = new Dog();
 *        Many different animals together   | Animal Type (array/list)
 *        Dog-specific methods needed       | Dog dog = new Dog();
 *
 * 8. Inheritance vs Parent Type vs Polymorphism
 *    These three ideas are connected but different:
 *
 *    a. Inheritance - 
 *       - "Child gets the parent's code"
 *       - Ex: class Dog extends Animal
 *       - Dog automatically gets the methods of Animal.
 *
 *    b. Parent Type - 
 *        - "One type can hold many child objects"
 *        - Ex:
 *          - Animal a1 = new Dog();   // a1 points to a Dog
 *          - Animal a2 = new Cat();   // a2 points to a Cat
 *          - Both variables have the same type (Animal),
 *            but they hold different objects.
 *
 *    c. Polymorphism - 
 *       - "Same call, different behavior"
 *       - Ex: 
 *         - a1.sound();   // Dog barks
 *         - a2.sound();   // Cat meows
 *         - The same method name gives different results, based on the real object.
 *
 *    Expected Output:
 *       Dog barks      <- from the loop (first object in the array)
 *       Cat meows      <- from the loop (second object in the array)
 *       Dog barks      <- from a1.sound()
 *       Cat meows      <- from a2.sound()
 * 
 * 9. Why do we use Polymorphism?
 *    - Flexible
 *    - Reusable
 *    - Easy to extend
 *    - Less dependent on specific classes
 */

/**

*/


/* Parent class: it has the common method that children can change. */
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

/* Child class 1: Dog "is an" Animal, but it makes its own sound. */ 
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

/* Child class 2: Cat "is an" Animal, but it makes its own sound. */ 
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Main {
    public static void main(String[] args) {

        /** 
         * PART 1: Parent Type Holding Child Objects
         * - Treat every object as Animal
         * - One parent type (Animal) can hold different child objects.
         * - Animal:
         *   |-- Dog
         *   |-- Cat
         */

        Animal a1 = new Dog(); /* a1 holds a Dog object */
        Animal a2 = new Cat(); /* a2 holds a Cat object */

        /**
         * PART 2: Runtime Polymorphism
         * - Idea: Same method call, different behavior using method overriding.
         * - Java runs the version of the real object (Dog or Cat).
         *   Animal a1 = new Dog();
        */

        a1.sound(); // Dog barks
        a2.sound(); // Cat meows

        /**
         * PART 3: Array of Parent Type + Loop
         * - Write the code once, use it for every kind of Animal.
         * - An Animal array can store Dog and Cat objects together.
         * - The loop takes one animal at a time and calls sound().
         *
         * Output:
         *   - Dog barks
         *   - Cat meows
         */

        Animal[] animals = {
            new Dog(),
            new Cat()
        };

        for(Animal animal : animals) {
            animal.sound();
        }


    }
}