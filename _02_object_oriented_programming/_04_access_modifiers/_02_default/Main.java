class User {
    /* Default access */
    String password = "secret234";

    void printPassword() {
        System.out.println(password);
    }
}

public class Main {
    public static void main(String[] args) {

        User user = new User();

        /* Accessible: Both classes are in the same package     */
        System.out.println(user.password); /* Output: secret234 */
    }
}