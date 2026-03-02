import java.util.ArrayList;
import java.util.Scanner;

import model.User;
import service.UserService;  

public class Main {

    static ArrayList<User> users = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static UserService userService = new UserService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Create");
            System.out.println("2. Read");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1: createUser(); break;
                case 2: readUsers(); break;
                case 3: updateUser(); break;
                case 4: deleteUser(); break;
                case 5: System.exit(0);
            }
        }
    }

    static void createUser() {
        
    System.out.print("Enter ID: ");
    int id = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter Name: ");
    String name = scanner.nextLine();

    System.out.print("Enter Email: ");
    String email = scanner.nextLine();

     boolean result = userService.createUser(new User(id, name, email));

    if (result) {
        System.out.println("User added successfully!");
    } else {
        System.out.println("Invalid data or duplicate ID!");
    }
    }

    static void readUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }

    static void updateUser() {
        System.out.print("Enter ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (User user : users) {
            if (user.getId() == id) {
                System.out.print("New Name: ");
                user.setName(scanner.nextLine());

                System.out.print("New Email: ");
                user.setEmail(scanner.nextLine());
                System.out.println("Updated!");
                return;

            }
        }
        System.out.println("User not found.");
    }

    static void deleteUser() {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();

        users.removeIf(user -> user.getId() == id);
        System.out.println("Deleted if existed.");
    }
}