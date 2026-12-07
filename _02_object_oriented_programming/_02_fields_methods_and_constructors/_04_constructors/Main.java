/**
 * Constructor:
 * - A constructor is a special part of a class.
 * - It runs automatically when an object is created.
 * - It is used to initialize the object's data.
 */

/**
 * What happens when we use new keyword?
 * - Student s1 = new Student("Suraj", 22);
 *   1. Object memory is allocated (in Heap)
 *   2. Object fields get default values
 *      - String = null
 *      - int    = 0
 *   3. constructor executes and initializes the fields
 *      - String name = "Suraj"
 *      - int age = 22
 *   4. Object reference is returned and stored in s1
 * 
 *       STACK                         HEAP
 *   ┌────────────────┐           ┌──────────────────┐
 *   │ s1 [Reference] | ────────► │ Student Object   │
 *   └────────────────┘           │                  │
 *                                │ name = "Suraj"   │
 *                                │ age  = 22        │
 *                                └──────────────────┘
 * 
 * Note:
 * - s1 stores the reference to the object, not the object itself.
 * - Using s1, we can access the object's fields and methods.
*/

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name; /* Object's field = incoming name */
        this.age = age;   /* Object's field = incoming age  */
    }
}

public class Main {
    public static void main(String[] args) {

        /* Constructor runs automatically during object creation */
        Student s1 = new Student("Surag", 22);

        /* Object data is initialized */
        // s1.name = "Surag"
        // s1.age = 22

        /* Access and print object data using reference s1 */
        System.out.println(s1.name); // Output: Surag
        System.out.println(s1.age);  // Output: 22
    }
}