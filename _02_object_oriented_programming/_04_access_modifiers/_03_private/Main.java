class User {
    private String password = "secret234";

    void printPassword() {
        System.out.println(password);
    }
}

public class Main {
    public static void main(String[] args) {

        User user = new User();

        /* Error: User.password is not visible outside the class */
        // System.out.println(user.password);
    }
}