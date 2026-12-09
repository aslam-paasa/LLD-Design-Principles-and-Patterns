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
 * super.field:
 * - Used to access a field of the immediate parent class.
 * - Useful when Parent and Child have fields with the same name.
 * - super.field refers to the Parent's field.
 * - this.field refers to the current object's field.
 *
 * Example:
 * - Animal is the Parent class.
 * - Dog is the Child class.
 * - Both classes have a field named name.
 * - super.name accesses the Parent's name.
 * - this.name accesses the Child's name.
 */


/* Animal is Parent */
class Animal {
    String name = "Animal";
}

/* Dog is Child */
class Dog extends Animal {

    /* Child has its own field with the same name */
    String name = "Dog";

    /* Access Child's field & Parent's field */
    void printName() {
        System.out.println(this.name);
        System.out.println(super.name);
    }
}

public class SuperWithFields {
    public static void main(String[] args) {

        /* Create Child object */
        Dog dog = new Dog();

        /* Access Parent and Child fields */
        dog.printName();
    }
}