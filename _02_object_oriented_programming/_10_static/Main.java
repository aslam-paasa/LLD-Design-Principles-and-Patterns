/**
 * Static keyword:
 * - It means a member belongs to the class rather than to individual objects.
 * - Normally, instance members belong to each object.
 * - Static members are shared by all objects of the class.
*/


/**
 * 1. Instance member vs Static member
 *    - Instance member (normal):
 *      - Every object gets its OWN copy.
 *      - Ex: every student has a different name.
 * 
 *    - Static member:
 *      - There is only ONE copy, shared by ALL objects.
 *      - It belongs to the class, not to any single object.
 *      - Ex: all students study in the same school.
 *
 *        class Student {
 *            String name;                    // instance: each student has own name
 *            static String school = "ABC";   // static: one school for everyone
 *        }
*/


/**
 * 2. Static variable
 *    - A static variable has one copy shared by all objects.
 *    - If one object changes it, ALL objects see the new value.
 *    - Common use: keep a count (how many objects are created).
 *
 *        static int count = 0;
 *
 *        Student(String name) {
 *            this.name = name;
 *            count++;      // same variable is increased every time
 *        }
 *
 *    - If count was a normal (instance) variable, every object would have
 *      its own count and it would always be 1.
*/


/**
 * 3. Static method
 *    - A static method belongs to the class.
 *    - We can call it WITHOUT creating an object, using the class name:
 *
 *        Student.showCount();
 *
 *    - Real examples you already know:
 *      - Math.sqrt(25)   -> we never write new Math()
 *      - main()          -> Java calls it without creating an object of Main
 *
 *    - Example: a helper class with a static method
 *
 *        class MathUtils {
 *            static int add(int a, int b) {
 *                return a + b;
 *            }
 *        }
 *
 *        int sum = MathUtils.add(10, 20);   // no need to write new MathUtils()
 *
 *    - add() does not need any object data. It only uses the numbers we give it.
 *    - Such "helper" methods are a perfect fit for static.
*/


/**
 * 4. Rules to remember
 *    - A static method can use only static members directly.
 *    - A static method cannot use instance members (like name) directly,
 *      because there may be no object, so "whose name?" has no answer.
 *    - A normal (instance) method can use both instance and static members.
 *    - A static method has no "this" (no current object).
 *
 *        static void showCount() {
 *            System.out.println(count);   // OK: count is static
 *            System.out.println(name);    // ERROR: name is an instance variable
 *        }
*/


/**
 * 5. How to access static members
 *    - Recommended: use the class name       -> Student.school
 *    - Possible but not recommended: use an object -> s1.school
 *      (It looks like school belongs to s1, but it does not. It is shared.)
*/


/**
 * 6. Quick comparison
 *
 *        Point                | Instance member         | Static member
 *        ---------------------|-------------------------|---------------------------
 *        Belongs to           | Each object             | The class
 *        Copies               | One per object          | Only one, shared
 *        Access using         | Object name             | Class name
 *        Needs an object?     | Yes                     | No
 *        Example              | name                    | school, count, MathUtils.add()
*/


/**
 * 7. When to use static?
 *    - Data that is the same for all objects (school name, company name).
 *    - A counter shared by all objects.
 *    - Helper methods that do not need object data (like Math.sqrt(), MathUtils.add()).
*/


/**
 * Expected Output:
 *    Rahul studies in ABC School
 *    Priya studies in ABC School
 *    Total students: 2
 *    Rahul studies in XYZ School
 *    Priya studies in XYZ School
 *    Sum: 30
 */


class Student {

    /**
     * 1. instance variable: each object has its own name 
    */
    String name;

    /**
     * 2. static variables: only one copy, shared by all students 
    */
    static String school = "ABC School";
    static int count = 0;

    Student(String name) {
        this.name = name;
        count++; // increases the shared counter for every new student
    }

    /**
     * 3. instance method: needs an object, can use name and school
     */
    void showDetails() {
        System.out.println(name + " studies in " + school);
    }

    /**
     * 4. static method: no object needed, can use only static members directly 
     */
    static void showCount() {
        System.out.println("Total students: " + count);
        // System.out.println(name);   // ERROR: static method cannot use instance variable
    }
}


/**
 * Helper class: it has no fields, only a static method.
 * - add() uses only the numbers given to it, so it does not need an object.
 */
class MathUtils {
    static int add(int a, int b) {
        return a + b;
    }
}

/**
 * Database class: static data and a static method, shared by the whole application.
 * - dbName and connectionCount have only one copy.
 * - connect() can be called without creating an object.
 */
class Database {
    static String dbName = "CollegeDB";
    static int connectionCount = 0;

    static void connect() {
        connectionCount++; // same shared counter is increased on every call
        System.out.println("Connected to " + dbName + ". Active connections: " + connectionCount);
    }
}

public class Main {
    public static void main(String[] args) {

        /**
         * PART 1: Create objects
         * - Each student has own name, but they share school and count.
         */
        Student s1 = new Student("Rahul");
        Student s2 = new Student("Priya");

        s1.showDetails(); // Rahul studies in ABC School
        s2.showDetails(); // Priya studies in ABC School


        /**
         * PART 2: Call a static method using the class name
         * - No object is needed.
         */
        Student.showCount(); // Total students: 2


        /**
         * PART 3: Change a static variable
         * - We change it only once, but ALL students see the new value.
         */
        Student.school = "XYZ School";

        s1.showDetails(); // Rahul studies in XYZ School
        s2.showDetails(); // Priya studies in XYZ School


        /**
         * PART 4: Static helper method
         * - MathUtils.add() is called with the class name only.
         * - We never write: new MathUtils()
         */
        int sum = MathUtils.add(10, 20);
        System.out.println("Sum: " + sum); // Sum: 30


        /**
         * PART 5: Static data and method in a Database class
         * - Database.connect() is called with the class name only.
         * - Both calls update the SAME connectionCount.
         */
        Database.connect(); // Connected to CollegeDB. Active connections: 1
        Database.connect(); // Connected to CollegeDB. Active connections: 2
    }
}