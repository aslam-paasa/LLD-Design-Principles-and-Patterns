/**
 * Access Modifiers:
 * - Access modifiers control where class members can be accessed from.
 *
 * Four Levels of Access:
 * 1. default:
 *    - Accessible only within the same package.
 *    - Also called package-private
 *    - No keyword is used.
 *
 * 2. private:
 *    - Accessible only inside the same class.
 *
 * 3. public:
 *    - Accessible from anywhere.
 *
 * 4. protected:
 *    - Accessible within the same package.
 *    - Also accessible in subclasses outside the package.
 */


class User {
    /* Public access */
    public String password = "secret234";

    void printPassword() {
        System.out.println(password);
    }
}

public class Main {
    public static void main(String[] args) {

        User user = new User();

        /* Accessible: Public members can be accessed from anywhere */
        System.out.println(user.password);
    }
}