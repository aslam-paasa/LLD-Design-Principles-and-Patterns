/**
 * Keywords:
 * 1. extends:
 *    - Used to inherit a class.
 *    - Ex: class Dog extends Animal
 *    - Dog can use the accessible fields and methods of Animal.
 *
 * 2. super:
 *    - Refers to the immediate parent class.
 *    - Used to access the parent's fields, methods, or constructor.
 *
 *    a. super.method() -> Calls the parent's method.
 *    b. super()        -> Calls the parent's constructor.
 *    c. super.field    -> Accesses the parent's field.
 *
 * super() with Constructor:
 * - Used to call the immediate parent's constructor.
 * - It must be the first statement inside the child constructor.
 * - It initializes the parent part of the child object.
 * - If not written, Java automatically calls the parent's
 *   no-argument constructor (if available).
 *
 * Example:
 * - Animal is the Parent class.
 * - Dog is the Child class.
 * - Dog passes its name to the Animal constructor using super(name).
 * - Parent constructor executes first, then Child constructor.
 */


/* Animal is Parent */
class Animal {
    String name;

    Animal(String name) {
        this.name = name;
        System.out.println("Animal Constructor");
    }
}

/* Dog is Child */
class Dog extends Animal {

    /* Call immediate Parent constructor */
    Dog(String name) {
        super(name);
        System.out.println("Dog Constructor");
    }

    /* Own method */
    void bark() {
        System.out.println("Barking...");
    }
}

public class SuperWithConstructor {
    public static void main(String[] args) {

        /* Create Child object */
        Dog dog = new Dog("Tommy");

        /* Access inherited Parent field */
        System.out.println(dog.name);

        /* Own method of Child */
        dog.bark();
    }
}