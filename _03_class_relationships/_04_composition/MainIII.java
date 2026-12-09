import java.util.ArrayList;
import java.util.List;

/**
 * Composition:
 * - "Owns" relationship.
 * - A Whole strongly owns its Parts.
 * - Parts are created and managed by the Whole.
 * - Parts depend on the Whole for their lifecycle.
 *
 * Example:
 *       Order ◆──────── OrderItem
 *          1                 *
 *
 * - An Order owns multiple OrderItems.
 * - OrderItems are created as part of the Order.
 * - In this model, OrderItems are not exposed independently.
 *
 * - When Order becomes unreachable, its OrderItems also become
 *   eligible for Garbage Collection if no other references exist.
 */

/**
 * Question:
 * - An order on Swiggy has many orderItems (2 x Paneer Tikka, 1 x Naan).
 * - Aggregation or Composition?
 * 
 * Solution:
 * - Compositon
 * - Order creates and owns its OrderItems.
 * - OrderItems belong to that specific Order.
 * - If the Order is deleted, its OrderItems are also deleted.
*/

class OrderItem {
    String product;
    int quantity;

    OrderItem(String product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}

class Order {
    private final String orderId;
    private final List<OrderItem> items = new ArrayList<>();

    /**
     * 2. Composition: Order creates and owns its OrderItems.
     */
    Order(String orderId) {
        this.orderId = orderId;

        items.add(new OrderItem("Laptop", 1));
        items.add(new OrderItem("Mouse", 2));
    }

    void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Items:");

        for (OrderItem item : items) {
            System.out.println(item.product + " - " + item.quantity);
        }
    }
}

public class MainIII {
    public static void main(String[] args) {

        /**
         * 1. Order creates and owns its OrderItems.
         */
        Order order = new Order("ORD101");
        order.displayOrder();

        /**
         * 3. Removing the reference to Order.
         *    - Order and its OrderItems become eligible for GC if no other references exist.
         */
        order = null;

        // order.displayOrder(); // NullPointerException
        System.out.println("\nOrder reference removed.");
    }
}