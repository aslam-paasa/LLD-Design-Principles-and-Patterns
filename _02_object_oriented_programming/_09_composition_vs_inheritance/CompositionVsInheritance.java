/**
 * Composition vs Inheritance:
 * - Both inheritance and composition are used to create relationships b/w classes.
 *   - Inheritance = "is-a" relationship
 *   - Composition = "has-a" relationship
*/ 

/** 
 * 1. Inheritance - "IS-A"
 *    - Inheritance means one class inherits properties and methods from another class.
 *    - "extends" enables inheritance.
 *    - Example:
 *      - class Dog extends Animal { }  => Dog is an Animal
 *      - class Cat extends Animal { }  => Cat is an Animal
 *      - So, cat and dog can use Animal methods like eat(), sound().
*/

/**
 * 2. Composition - "HAS-A"
 *    - Composition means one class contain or uses an object of another class.
 *    - No extends, we create an object of the other class inside the class.
 *    - Example: 
 *      - Car just holds an Engine.
 *      - startCar() internally call engine.start()
 * 
 *      class Engine {
 *         void start() {
 *            System.out.println("Engine started");
 *         }
 *      }
 * 
 *      class Car {
 *         Engine engine = new Engine();
 *         
 *         void startCar() {
 *            engine.start();
 *         }
 *      }
 * 
 *    Note:
 *    - Car does not get the Engine's methods automatically.
 *    - Car calls them using the object: engine.start();
*/


/**
 * 3. Inheritance se saare methods mil jaate hain, to Composition kyun?
 *    - Question: extends se parent ke saare methods mil jaate hain.
 *      Phir object field mein rakhne ki zaroorat kyun?
 *    - Answer: Saare methods milna hi kabhi-kabhi problem hota hai.
 *
 *    a. Inheritance mein bina maange sab kuch mil jaata hai
 *
 *        class Engine {
 *            void start() { ... }
 *            void changeOil() { ... }
 *            void setRPM(int rpm) { ... }
 *        }
 *
 *        class Car extends Engine { }
 *
 *        Car car = new Car();
 *        car.changeOil();   ==> Car ke user ko ye kyun dikh raha hai?
 *        car.setRPM(9000);  ==> Ye bhi?
 *
 *        - Car ko sirf start() chahiye tha, par Engine ke saare methods
 *        - Car ke bahar bhi khul gaye.
 *
 *        Composition mein hum chunte hain kya dikhana hai:
 *
 *        class Car {
 *            private Engine engine;
 *
 *            void drive() {
 *                engine.start();   // sirf wahi use kiya jo chahiye
 *            }
 *        }
 *
 *        - Bahar se sirf car.drive() dikhega.
 *        - Engine ke baaki methods andar chhupe rahenge.
 *
 *    b. Java mein sirf EK class extend kar sakte hain
 *
 *        class Car extends Engine, GPS, MusicSystem   // ERROR
 *
 *        Composition mein jitne chahiye utne fields rakh sakte hain:
 *
 *        class Car {
 *            Engine engine;
 *            GPS gps;
 *            MusicSystem music;
 *        }
 *
 *    c. Part ko badalna easy hai
 *
 *        class Car {
 *            Engine engine;
 *            Car(Engine engine) { this.engine = engine; }
 *        }
 *
 *        new Car(new PetrolEngine());
 *        new Car(new ElectricEngine());   // Car ka code same, bas engine badal gaya
 *
 *        - "extends PetrolEngine" likhne par Car hamesha petrol wali hi rahegi.
 *        - Electric chahiye to naya class likhna padega.
 *
 *    d. Parent badla to child toot sakta hai
 *        - Agar Engine ka method start() ka naam ignite() kar diya,
 *          to extends wali Car ka code toot sakta hai.
 *        - Composition mein sirf ek jagah (engine.ignite()) badalna padta hai.
*/

/**
 * When to use what?
 * a. Inheritance: 
 *    - Jab parent ke saare methods chahiye aur polymorphism chahiye
 *    - Ex: Animal a = new Dog();).
 * b. Composition: 
 *    - Jab kisi class ke kuch hi methods use karne ho, ya 
 *    - Ek se zyada classes ki functionality chahiye, ya 
 *    - baad mein part badalna ho.
*/

/**
 * Expected Output:
 *    Animal eats
 *    Dog barks
 *    Engine starts
 *    Car is running
 */




/**
 * Part-1: Inheritance
*/

/* Dog IS-A Animal */
class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}

/* Dog extends Animal, so Dog gets eat() automatically. */
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}



/**
 * Part-2: COMPOSITION
*/  


/* Car HAS-A Engine */
class Engine {
    void start() {
        System.out.println("Engine starts");
    }
}

/* Car does not extend Engine. It keeps an Engine object as a field. */
class Car {
    Engine engine; // HAS-A relationship

    Car(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start(); // Car uses the Engine's method through the object
        System.out.println("Car is running");
    }
}

public class CompositionVsInheritance {
    public static void main(String[] args) {

        /**
         * PART 1: Inheritance (IS-A)
         * - Dog did not write eat(), but it gets it from Animal.
         */
        Dog dog = new Dog();
        dog.eat();  // Animal eats
        dog.bark(); // Dog barks


        /**
         * PART 2: Composition (HAS-A)
         * - First we create the Engine, then we give it to the Car.
         * - Car uses the Engine by calling engine.start().
         */
        Engine engine = new Engine();
        Car car = new Car(engine);
        car.drive(); // Engine starts, then Car is running
    }
}
