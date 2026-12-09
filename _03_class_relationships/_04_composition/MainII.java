import java.util.ArrayList;
import java.util.List;

/**
 * Composition:
 * - "Owns" relationship.
 * - A Whole strongly owns its Parts.
 * - Parts are created and managed by the Whole.
 * - Parts are not shared with other Wholes.
 *
 * Example:
 *       Car ◆──────── Engine
 *          1              1
 *
 * - Car owns its Engine.
 * - Engine is created as part of the Car.
 * - Engine's lifecycle is managed by the Car in this model.
 *
 * Association vs Aggregation vs Composition:
 * - Association: Objects interact with each other.
 * - Aggregation: One object has Parts that can exist independently.
 * - Composition: One object owns Parts whose lifecycle depends on it.
 *
 * Important:
 * - All three relationships can have similar Java code.
 * - Difference is in the meaning and ownership of the relationship.
 */

class Engine {
    String type;

    Engine(String type) {
        this.type = type;
    }
}

class Car {
    private final Engine engine;

    /**
     * 2. Composition: Car creates and owns its Engine 
     */
    Car(String engineType) {
        this.engine = new Engine(engineType);
    }

    void display() {
        System.out.println("Car Engine: " + engine.type);
    }
}

public class MainII {
    public static void main(String[] args) {

        /**
         * 1. Car creates and owns its Engine 
         */
        Car car = new Car("Petrol");
        car.display();
    }
}