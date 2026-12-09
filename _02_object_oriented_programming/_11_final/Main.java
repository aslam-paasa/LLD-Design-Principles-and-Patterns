/**
 * final keyword:
 * - final is used to restrict modification, overriding, or inheritance.
 * - It means "cannot be changed" after it is set.
 * - It can be used with a variable, a method and a class.
 *   a. final variable -> value cannot be changed
 *   b. final method   -> cannot be overridden by a child class
 *   c. final class    -> cannot be extended (no child class)
*/


/**
 * 1. final variable
 *    - A final variable can be given a value only ONCE.
 *    - After that, we cannot change it. Java gives a compile error.
 *
 *        final int MAX_MARKS = 100;
 *        MAX_MARKS = 200;              // ERROR: cannot assign a value to a final variable
 *
 *    - Use it for constants (values that should never change).
 *    - Naming rule: write constants in CAPITAL letters with underscore.
 *      Ex: MAX_MARKS, COLLEGE_NAME
 *
 * 
 *    a. Blank final variable (value given later, in the constructor)
 *        - We can declare a final field without a value and set it once in the constructor.
 *        - Ex: roll number is decided when the student object is created,
 *              and after that it should never change.
 *
 *            final int rollNo;
 *
 *            Student(int rollNo) {
 *                this.rollNo = rollNo;   // OK: first and only time
 *            }
 *
 * 
 *    b. final with an object (reference)
 *       - For objects, final prevents changing the object reference.
 *       - But the data inside the same object CAN still change.
 *
 *            final Student s = new Student(3, "Amit");
 *            s.name = "Amit Kumar";            // OK: changing data inside the object
 *            s = new Student(4, "Neha");       // ERROR: cannot point to another object
*/


/**
 * 2. final method
 *    - A final method cannot be overridden by a child class.
 *    - Use it when you want the method to work in exactly one way for all children.
 *    - The child class still gets the method and can use it. It just cannot change it.
 *
 *    Example:
 * 
 *        class Student {
 *            final void showDetails() { ... }
 *        }
 *
 *        class PGStudent extends Student {
 *            void showDetails() { ... }    // ERROR: cannot override a final method
 *        }
*/


/**
 * 3. final class
 *    - A final class cannot be extended. Nobody can make a child class of it.
 *    - Use it when the class is complete and should not be changed by inheritance.
 *    - Real example you already know: String is a final class.
 *
 *        final class Principal { ... }
 *
 *        class VicePrincipal extends Principal { }   // ERROR: cannot inherit from final class
*/


/**
 * 4. static final (constant for the whole class)
 *    - We often write static and final together.
 *      - static -> only one copy, shared by all objects
 *      - final  -> the value can never change
 *
 *        static final String COLLEGE_NAME = "ABC College";
 *
 *    - It works like a constant: one shared value for the whole college.
 *    - Real example: Math.PI
*/


/**
 * 5. Quick comparison
 *    +-----------------+---------------------------------------+----------------------------+
 *    | Used with       | What it stops                         | Example                    |
 *    +-----------------+---------------------------------------+----------------------------+
 *    | Variable        | Changing the value                    | final int MAX_MARKS = 100; |
 *    | Method          | Overriding in a child class           | final void showDetails()   |
 *    | Class           | Extending (making a child class)      | final class Principal      |
 *    +-----------------+---------------------------------------+----------------------------+
*/


/**
 * 6. final vs static (do not confuse them)
 *    - static -> ONE copy shared by all objects (about sharing)
 *    - final  -> value cannot change (about protection)
 *    - They are different. 
 *    - A variable can be static, final, both or none.
*/



class Student {

    String name;

    /**
     * 1. blank final variable: set only once, inside the constructor
     */
    final int rollNo;

    /**
     * 2. static final: one shared constant for the whole college
     */
    static final String COLLEGE_NAME = "ABC College";

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        // this.rollNo = 99;   // ERROR: final variable can be set only once
    }

    /**
     * 3. final method: child classes can use it but cannot override it
     */
    final void showDetails() {
        System.out.println(name + " (Roll No: " + rollNo + ") studies in " + COLLEGE_NAME);
    }
}


/**
 * PGStudent gets showDetails() from Student, but cannot change it.
 */
class PGStudent extends Student {

    PGStudent(int rollNo, String name) {
        super(rollNo, name);
    }

    // void showDetails() { }   // ERROR: cannot override final method
}


/**
 * 4. final class: nobody can extend it
 */
final class Principal {
    void show() {
        System.out.println("Principal manages the college");
    }
}

// class VicePrincipal extends Principal { }   // ERROR: cannot inherit from final class



public class Main {
    public static void main(String[] args) {

        /**
         * PART 1: final fields of an object
         * - rollNo and COLLEGE_NAME cannot be changed after they are set.
         */
        Student s1 = new Student(1, "Rahul");
        s1.showDetails();

        // s1.rollNo = 5;                          // ERROR: rollNo is final
        // Student.COLLEGE_NAME = "XYZ College";   // ERROR: COLLEGE_NAME is final


        /**
         * PART 2: final local variable
         */
        final int MAX_MARKS = 100;
        // MAX_MARKS = 200;   // ERROR: cannot change a final variable
        System.out.println("Max marks: " + MAX_MARKS);


        /**
         * PART 3: final method is still inherited
         * - PGStudent can call showDetails(), it just cannot override it.
         */
        PGStudent pg = new PGStudent(2, "Priya");
        pg.showDetails();


        /**
         * PART 4: final with an object (reference)
         * - s2 cannot point to another object.
         * - But the data inside the same object can change.
         */
        final Student s2 = new Student(3, "Amit");
        s2.name = "Amit Kumar";                 // OK: changing data inside the object
        // s2 = new Student(4, "Neha");         // ERROR: s2 is final, cannot point to a new object
        s2.showDetails();


        /**
         * PART 5: final class
         * - We can create its object and use it.
         * - We just cannot extend it.
         */
        Principal principal = new Principal();
        principal.show();
    }
}