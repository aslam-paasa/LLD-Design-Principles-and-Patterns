/**
 * Fields and Constructors in Abstract Class:
*/

/**
 * 1. Can an abstract class have fields?
 *    - YES. An abstract class can have normal fields (variables), just like a normal class.
 *    - Child classes get these fields automatically (inheritance).
 *
 *        abstract class Employee {
 *            String name;       // field
 *            int id;            // field
 *        }
 *
 *    - Use it when ALL children need the same data.
 *      Ex: every employee has a name and an id.
*/


/**
 * 2. Can an abstract class have a constructor?
 *    - YES. An abstract class can have a constructor too.
 *    - But we CANNOT call it directly with new:
 *
 *        Employee e = new Employee("Amit", 100);   // ERROR: Employee is abstract
 *
 *    - Then why does it need a constructor?
 *      - The constructor runs when a CHILD object is created.
 *      - It is used to set up the common fields (name, id) in one place.
*/


/**
 * 3. How does the child call the parent constructor?
 *    - The child uses super(...) to call the parent constructor.
 *
 *        class FullTimeEmployee extends Employee {
 *            FullTimeEmployee(String name, int id, double monthlySalary) {
 *                super(name, id);    // calls Employee(String name, int id)
 *                ...
 *            }
 *        }
 *
 *    - super(...) must be the FIRST line inside the child constructor.
 *    - If the parent has a constructor with parameters, the child MUST call
 *      super(...) with matching values, otherwise Java gives a compile error.
*/


/**
 * 4. Order of execution (when we write: new FullTimeEmployee("Rahul", 101, 50000))
 *    Step 1: FullTimeEmployee constructor starts.
 *    Step 2: super(name, id) runs -> Employee constructor runs first.
 *    Step 3: Employee constructor finishes (name and id are set).
 *    Step 4: FullTimeEmployee constructor continues with the rest of its code.
 *    - Simple rule: PARENT constructor runs first, then CHILD constructor.
*/


/**
 * 5. Why is Employee a good example of abstract class?
 *    - Every employee has a name, an id and gets a salary (common part).
 *    - But the salary is calculated differently (different part):
 *      - FullTimeEmployee -> fixed monthly salary
 *      - PartTimeEmployee -> hours worked x hourly rate
 *    - So:
 *      - Common data (name, id)         -> fields + constructor in Employee
 *      - Common behavior (showDetails)  -> normal method in Employee
 *      - Different behavior (salary)    -> abstract method calculateSalary()
*/


/**
 * 6. Quick summary
 *    - Abstract class can have fields          -> YES
 *    - Abstract class can have a constructor   -> YES
 *    - Can we do new on an abstract class?     -> NO
 *    - Who runs the abstract constructor?      -> Child class, using super(...)
*/


/**
 * Expected Output:
 *    Employee constructor: Rahul
 *    FullTimeEmployee constructor
 *    Employee constructor: Priya
 *    PartTimeEmployee constructor
 *    ID: 101, Name: Rahul
 *    Salary: 50000.0
 *    ID: 102, Name: Priya
 *    Salary: 12000.0
 */


/* Abstract class with fields, a constructor, an abstract method and a normal method. */
abstract class Employee {

    /* fields: every employee has a name and an id */
    String name;
    int id;

    /* constructor: sets the common fields (runs when a child object is created) */
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Employee constructor: " + name);
    }

    /* abstract method: no body, each child calculates salary in its own way */
    abstract double calculateSalary();

    /* normal method: same for all employees, children get it automatically */
    void showDetails() {
        System.out.println("ID: " + id + ", Name: " + name);
        System.out.println("Salary: " + calculateSalary()); // runs the child's version
    }
}


/* Full time employee: gets a fixed monthly salary. */
class FullTimeEmployee extends Employee {

    double monthlySalary; // field only for full time employees

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id); // must be the first line
        this.monthlySalary = monthlySalary;
        System.out.println("FullTimeEmployee constructor");
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}


/* Part time employee: gets paid by the hour. */
class PartTimeEmployee extends Employee {

    int hoursWorked;    // field only for part time employees
    double hourlyRate;  // field only for part time employees

    PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id); // must be the first line
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
        System.out.println("PartTimeEmployee constructor");
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class MainPartII {
    public static void main(String[] args) {

        /**
         * PART 1: Cannot create an object of an abstract class
         */
        // Employee employee = new Employee("Amit", 100);   // ERROR: Employee is abstract


        /**
         * PART 2: Creating child objects
         * - Parent constructor runs first, then child constructor.
         */
        Employee e1 = new FullTimeEmployee("Rahul", 101, 50000);
        Employee e2 = new PartTimeEmployee("Priya", 102, 80, 150); // 80 hours x 150 = 12000


        /**
         * PART 3: Using the fields and the methods
         * - showDetails() is a normal method that uses the fields name and id.
         * - Inside it, calculateSalary() runs the child's own version.
         */
        e1.showDetails(); // Salary: 50000.0
        e2.showDetails(); // Salary: 12000.0
    }
}