package builder;

public class Main {

    public static void main(String[] args) {

        User user = new User.Builder("Fernando", "fernando@email.com")
                .age(26)
                .phone("600123456")
                .build();

        System.out.println("User created successfully");
    }
}