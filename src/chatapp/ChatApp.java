package chatapp;
import java.util.Scanner;

public class ChatApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Create your account.");

        System.out.println("Enter your name:");
        String firstName = scanner.nextLine();

        System.out.println("Enter your surname:");
        String surname = scanner.nextLine();

        // Create Login object
        Login login = new Login(firstName, surname);

        System.out.println("Enter username:");
        String username = scanner.nextLine();

        System.out.println("Enter password:");
        String password = scanner.nextLine();

        System.out.println("Enter South African phone number:");
        String phoneNumber = scanner.nextLine();

        // Register
        String message = login.registerUser(username, password, phoneNumber);
        System.out.println(message);
        
        if(message.equals("Account created successfully.")) { 
            // Login
            System.out.println("Now login to your account:");
            System.out.println("Enter your username:");
            String loginUsername = scanner.nextLine();

            System.out.println("Enter your password:");
            String loginPassword = scanner.nextLine();

            boolean status = login.loginUser(loginUsername, loginPassword);
            System.out.println(login.returnLoginStatus(status));
        }
    }
}