/**
 * this keyword:
 * - "this" is a reference (pointing) to the current object.
 * - It is used to access the current object's fields and methods.
 *
 * Example: 
 * 1. Student s1 = new Student "Rahul", 20);
 * 2. Student s2 = new Student("Raj, 20");
 * 
 * - When s1 calls a method, "this" refers to s1's object.
 * - When s2 calls a method, "this" refers to s2's object.
 * - So, "this" changes its reference based on which object is calling the method.
 *
 *   +------------------------+-----------------------+
 *   |  s1.sayHelloToName()   |  s2.sayHelloToName()  | 
 *   |       |                |       |               | 
 *   |       V                |       V               | 
 *   |  this.name = "Rahul"   |  this.name = "Raj"    | 
 *   +------------------------+-----------------------+
 *   |  Output: Hello Rahul   |  Output: Hello Raj    |
 *   +------------------------+-----------------------+ 
 *
 * Note:
 * - The same method code is used by both objects.
 * - "this" refers to the object that is currently calling the method.
 * - This is called switching the context.
 */


class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    /* this refers to s1 or s2, based on the calling object */
    String sayHelloToName() {
        return "Hello" + this.name; 
    }
}
 
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Rahul");
        System.out.println(s1.sayHelloToName());

        /* Switching the context */
        Student s2 = new Student("Raj");
        System.out.println(s2.sayHelloToName());
    }
}