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
 * 3. Method Overriding:
 *    - It happens when a child class provides its own implementation of a method
 *      inherited from the parent class.
 *    - Child redefines parent method with same signature, new body.
 * 
 *    Example:
 *    - Animal is the Parent class.
 *    - Dog is the Child class.
 *    - Animal defines sound().
 *    - Dog overrides sound() with its own implementation.
 *    - dog.sound() calls the Child's overridden method.
 */


class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

/* Dog is Child */
class Dog extends Animal {

    /* Override Parent's method */
    @Override
    void sound() {
        System.out.println("Dog makes sound");
    }
}

public class Main {
    public static void main(String[] args) {

        /* Create Child object */
        Animal animal = new Dog();

        /* Calls Child's overridden method */
        animal.sound();
    }
}