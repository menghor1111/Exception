import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class UserApp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        List<User> users = new ArrayList<>();

        while (true) {
            try {
                System.out.println("\n-----------[User Registration]-----------");
                System.out.print("Enter ID (start with ISTAD-): ");
                String id = input.nextLine();

                System.out.print("Enter Username (5 character up): ");
                String userName = input.nextLine();

                System.out.print("Enter Password (Strong Pass): ");
                String password = input.nextLine();

                System.out.print("Enter Email: ");
                String email = input.nextLine();

                System.out.print("Enter Role (ADMIN/USER/SUBSCRIBER): ");
                String role = input.nextLine().toUpperCase();

                User newUser = new User(id, userName, password, email, Collections.singleton(role));
                users.add(newUser);

                System.out.println("Success: User registered successfully!");
                System.out.println(newUser);

                System.out.print("\nDo you want to add another user? (y/n): ");
                if (!input.nextLine().equalsIgnoreCase("y")) break;

            } catch (UserValidateException e) {
                System.err.println("Validation errors: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
        System.out.println("Total users registered: " + users.size());
    }
}