/**
 * Enums:
 * - An enum is a special type used to represent a fixed set of constants.
 * - Use enums whena value can only be one of a predefined set of options.
 * - enum keywords, UPPERCASE letters
 *
 *    1. Basic Enum:
 *
 *       enum Day {
 *           MONDAY, TUESDAY, WEDNESDAY,
 *           THURSDAY, FRIDAY, SATURDAY, SUNDAY
 *       }
 *
 *       Day today = Day.MONDAY;
 *
 *    2. Enum Methods:
 *       - Enums can contain methods, constructors and fields.
 *       - this represents the current enum constant.
 *
 *    3. Enum with Fields and Constructors:
 *       - Each enum constant can have its own value.
 *       - Constructor initializes the value.
 *       - Getter provides access to the value.
 */

enum Status {
    PENDING,
    SUCCESS,
    FAILED;

    void print() {
        System.out.println(this);
    }
}

/**
 * Enum with Fields and Constructor
 */
enum Level {
    LOW(1),
    MEDIUM(2),
    HIGH(3);

    private final int value;

    Level(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

public class Enums {
    public static void main(String[] args) {

        /* 1. Using Enum Constants */
        Status status = Status.SUCCESS;
        System.out.println(status); // SUCCESS

        /* 2. Calling Enum Method */
        status.print(); // SUCCESS

        /* 3. Enum with Custom Values */
        Level level = Level.HIGH;
        System.out.println(level.getValue()); // 3
    }
}