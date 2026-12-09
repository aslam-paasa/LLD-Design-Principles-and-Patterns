/**
 * Composition:
 * - "owns"
 * - A whole owns its parts completely.
 * - The parts are created by the whole, not shared with anyone else, 
 *   and die when the whole dies.
 * 
 * Example:
 *       House ◆──────── Room
 *          1                *
 * 
 * - House owns multiple Rooms.
 * - Rooms are created as part of the House.
 * - Rooms cannot exist independently of the House.
*/

/**
 * Association vs Aggregation vs Composition:
 * - Association: Objects interact with each other.
 * - Aggregation: One object has other objects as parts.
 * - Composition: One object strongly owns its parts.
 * 
 * Important:
 * - Association, Aggregation and Composition can have similar Java code.
 * - Difference is in the meaning and ownership of their relationship.
*/


class Room {
    String name;

    Room(String name) {
        this.name = name;
    }
}

class House {
    private final List<Room> rooms = new ArrayList<>();

    /**
     * 2. Rooms are managed as part of the House
     *    - Composition: House creates and owns its Rooms
    */
    House() {
        rooms.add(new Room("Bedroom"));
        rooms.add(new Room("Kitchen"));
        rooms.add(new Room("Living Room"));
    }

    void displayRooms() {
        System.out.println("Rooms in House:");
        for (Room room : rooms) {
            System.out.println(room.name);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        /** 
         * 1. House creates and owns its Rooms 
         */
        House house = new House();
        house.displayRooms();
    }
}