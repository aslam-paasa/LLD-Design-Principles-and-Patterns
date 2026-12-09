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
 * Example:
 * - Animal is the Parent class.
 * - Dog is the Child class.
 * - Dog inherits eat() and sound() from Animal.
 * - Dog can also define its own method, such as bark().
 */


/* Animal is Parent */
class Animal {
    void sound() {
        System.out.println("Animal Sound");
    }

    void eat() {
        System.out.println("Eating...");
    }
}

/* Dog is Child */
class Dog extends Animal {

    /* super.sound() calls immediate parent method, fields and constructor */ 
    void sound() {
        super.sound();
        System.out.println("Woof Woof !!!");
    }

    /* Own method */
    void bark() {
        System.out.println("Barking...");
    }
}

public class SuperWithMethod {
    public static void main(String[] args) {

        /* Create Child object */
        Dog dog = new Dog();

        /* Inherited method from Parent */
        dog.eat();
        dog.sound();

        /* Own method of Child */
        dog.bark();
    }
}