/**
 * What is a class?
 * - A class is a blueprint/template used to create objects.
 * - It defines:
 *   a. Properties - what an object has
 *   b. Methods    - what an object can do
*/

/**
 * What is an object?
 * - An object is an instance of a class.
 * - Ex: Car car1 = new Car();
 *   - Car is the class (blueprint)
 *   - car1 is the reference variable used to access the object.
 *   - new Car() creates a new Car object in memory.
 *   - Car car1 = new Car() creates a Car object and stores its reference in car1.
*/

/**
 * What is an Object?
 * - An object is an instance of a class.
 * - Example: Car car1 = new Car();
 *   1. Car
 *      - Class (Blueprint of an object).
 *  
 *   2. new Car()
 *      - Creates a Car object in memory.
 *  
 *   3. Reference
 *      - A way to find and access an object in memory.
 *      - Like an address that tells us where the object is.
 *  
 *   4. car1
 *      - A variable that holds the object's reference.
 *      - We use it to access the object.
 *  
 *   5. Car car1 = new Car();
 *      - Creates a Car object and stores its reference in car1.
 */


/* Creating our first class */
class Car {
    String brand;
    String color;

    void drive() {
        System.out.println("Driving the car");
    }
}

public class Main {
    public static void main(String[] args) {

        /* Creating multiple instances of Car Blueprint */
        Car car1 = new Car();
        Car car2 = new Car();
        Car car3 = new Car();

        /* Setting Object Properties */
        car1.brand = "BMW";
        car2.brand = "Mercedes";
        car3.brand = "Audi";

        car1.color = "Red";
        car2.color = "Blue";
        car3.color = "Green";

        /* Using objects */
        car1.drive();
        car2.drive();
        car3.drive();
    }
}
