/**
 * Fields:
 * - Fields are variables declared inside a class.
 * - They store the data of an object.
 * - Each object gets its own copy of instance fields.
*/

/**
 * Stack vs Heap:
 * - Stack and Heap are two memory areas used by a program while running.
 *
 * 1. Stack
 *    - Stores method execution data and local variables.
 *    - Memory is managed automatically.
 *    - Fast, but has limited size.
 *
 * 2. Heap
 *    - Stores objects created using new.
 *    - Object fields are stored inside the object in Heap memory.
 *    - Memory is managed by Java's Garbage Collector.
 *    - Larger and more flexible than the Stack.
 *
 * Example:
 *   Student s1 = new Student();
 *   s1.name = "Suraj";
 *   s1.age = 22;
*/

/**
 * Memory Diagram:
 *
 *       STACK                         HEAP
 *   ┌────────────────┐           ┌──────────────────┐
 *   │ s1 [Reference] | ────────► │ Student Object   │
 *   │                │           │                  │
 *   └────────────────┘           │ name = "Suraj"   │
 *                                │ age  = 22        │
 *                                └──────────────────┘
 *
 * - s1 is a local reference variable stored in the Stack frame.
 * - new Student() creates a Student object in Heap memory.
 * - name and age are fields stored inside the Heap object.
 * - s1 holds the reference used to access that object.
 */

class Student {
    String name;
    int age;
}

public class Main {
    public static void main(String[] args) {

        /* 1. Object Creation */
        Student s1 = new Student();

        /* 2. Setting Object Data (Object field) */
        s1.name = "Suraj";
        s1.age = 22;
    }
}