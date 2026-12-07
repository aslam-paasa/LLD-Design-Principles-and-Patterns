/**
 * Methods:
 * - A method defines the actions an object can perform.
*/

/**
 * What happens under the hood?
 * - Har object ke andar methods ki alag copy nahi banti.
 * - Object ke andar mainly uska data (fields) store hota hai.
 * - Method ka code class ke liye alag se store hota hai.
 * - Jab hum s1.study() call karte hain, Java us method ka code execute karta hai.
 * - The method's executable code is loaded separately by the JVM and is shared.
 *
 * Memory Diagram:
 *
 *       STACK                         HEAP
 *   ┌────────────────┐           ┌──────────────────┐
 *   │ s1 [Reference] | ────────► │ Student Object   │
 *   └────────────────┘           │                  │
 *                                │ name = "Suraj"   │
 *                                │ age  = 22        │
 *                                └──────────────────┘
 *
 *       METHOD AREA / JVM CLASS DATA
 *   ┌──────────────────────────────┐
 *   │ Student Class                │
 *   +──────────────────────────────+
 *   │ study() method code          │
 *   │                              │
 *   └──────────────────────────────┘
 *
 * - s1 object ko access karta hai.
 * - Student object mein name aur age store hain.
 * - study() ka code har object ke liye alag copy nahi hota.
 * - s1.study() call karne par JVM method ka code execute karta hai.
 */



class Student {
    String name;
    int age;

    void study() {
        System.out.println("Student is studying");
    }
}

public class Main {
    public static void main(String[] args) {

        /* 1. Creating a Student object */
        Student s1 = new Student();

        /* 2. Setting Object Data */
        s1.name = "Suraj";
        s1.age = 22;

        /* 3. Calling Object Method */
        s1.study();
    }
}