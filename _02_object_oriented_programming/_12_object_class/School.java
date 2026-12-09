/**
 * Object Class:
 *    - Object is the root class of Java's class hierarchy.
 *    - Every Java class directly or indirectly inherits Object.
 *    - Ex: class Student extends Object { }
 *
 *    Common Object Methods:
 *    a. toString() -> Returns a string representation of an object.
 *    b. equals()   -> Compares objects for equality.
 *    c. hashCode() -> Returns an object's hash code.
 *
 *    1. toString():
 *       - Default implementation generally returns ClassName@HashCode (Hexadecimal).
 *       - We can override it to provide meaningful object details.
 *
 *       Example:
 *           System.out.println(s1);
 *           // Student (name='Rahul')
 *
 *    2. equals():
 *       - Determines whether two objects are logically equal.
 *       - Default equals() checks whether both references point to the same object.
 *       - Override it to compare object data instead of references.
 *
 *       Example:
 *           s1.equals(s2); // true if their names are equal
 *
 *       Steps:
 *       a. this == obj       -> Same object? Return true.
 *       b. instanceof        -> Correct object type? Otherwise return false.
 *       c. Type Casting      -> Convert Object into Student.
 *       d. Compare Fields    -> Check whether their data is equal.
 * 
 *    3. hashCode():
 *       - Returns an integer hash value used by hash-based collections.
 *       - Used in HashMap, HashSet, etc. to organize and locate objects efficiently.
 *   
 *       - Contract:
 *         a. If equals() returns true, hashCode() MUST be the same.
 *         b. If hashCode() is the same, objects may still be unequal.
 *   
 *       - Important:
 *         Whenever equals() is overridden, hashCode() should also be overridden
 *         to maintain consistency in hash-based collections.
 */

class Student {
    String name = "Rahul";

    @Override
    public String toString() {
        return "Student (name='" + name + "')";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

public class School {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println(s1);                              // Student (name='Rahul')
        System.out.println(s1.equals(s2));                   // true: Both objects have the same name
        System.out.println(s1.hashCode() == s2.hashCode());  // true: Equal objects must have the same hashCode
    }
}