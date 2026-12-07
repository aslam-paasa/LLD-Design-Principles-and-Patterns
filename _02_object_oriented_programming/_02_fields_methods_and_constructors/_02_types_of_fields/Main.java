/**
 * Types of Fields:
 * 1. Instance Field
 *    - Belongs to an object.
 *    - Each object gets its own copy.
 *
 * 2. Static Field
 *    - Belongs to the class, not individual objects.
 *    - All objects share the same static field.
 *
 * 3. Final Field
 *    - Can be assigned only once.
 *    - Its value cannot be changed after initialization.
 */

class Student {

    /* Instance Fields */
    String name;
    int age;

    /* Static Field */
    static int count;

    /* Final Field */
    final int id = 101;
}

public class Main {
    public static void main(String[] args) {

        /* 1. Object Creation */
        Student s1 = new Student();

        /* 2. Setting Object Instance Fields */
        s1.name = "Suraj";
        s1.age = 22;

        /* 3. Accessing Final Field */
        System.out.println(s1.id);
    }
}