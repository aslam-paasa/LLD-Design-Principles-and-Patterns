/**
 * Inheritance:
 * - Inheritance allows one class to access the fields and methods of another class.
 * - It promotes code reuse and allows us to create a relationship b/w classes.
 * 
 * Keywords:
 * 1. extends:
 *    - Used to inherit a class.
 *    - Ex: class Dog extends Animal
 *    - Dog can use the accessible fields and methods of Animal.
 */


/* Animal is Parent */
class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

/* Dog is Child */
class Dog extends Animal {

    /* Own method */
    void bark() {
        System.out.println("Barking...");
    }
}

public class Main {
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