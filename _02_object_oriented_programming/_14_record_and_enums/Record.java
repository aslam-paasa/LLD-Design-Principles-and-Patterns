/**
 * Record:
 * - A record is a special type of class designed to store "immutable data"
 *   with less boilerplate code.
 * - Records are useful for simple data-carrying objects such as DTOs,
 *   API responses and configuration data.
 *
 * - Java automatically provides:
 *   1. Constructor
 *   2. Accessor methods
 *   3. equals()
 *   4. hashCode()
 *   5. toString()
 */

/**
 * 1. Traditional Approach:
 *    - Requires manually defining fields, constructor and accessor methods.
 */

class User {
    private final String name;
    private final int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String name() {
        return name;
    }

    public int age() {
        return age;
    }
}

/**
 * 2. Record Approach:
 *    - Java automatically generates the boilerplate code.
 *    - Record components are implicitly final.
 */
record UserRecord(String name, int age) {

    /* Custom Method */
    boolean isAdult() {
        return age >= 18;
    }

 }


public class Record {
    public static void main(String[] args) {

        User user1 = new User("Suraj", 22);
        System.out.println(user1.name());
        System.out.println(user1.age());

        UserRecord user2 = new UserRecord("Suraj", 22);
        System.out.println(user2.name());
        System.out.println(user2.age());
        System.out.println(user2.isAdult());

        /* Automatically generated toString() */
        System.out.println(user2);


        /* Immutable Data: Need a change? New Record */
        UserRecord updated = new UserRecord("Aman", 20);
        System.out.println(updated);
    }
}