import java.util.Scanner;

public class LoginScanner {

    public static void main(String[] args) {

        Scanner BSIT = new Scanner(System.in);

        String correctUsername = "Otilee";
        String correctPassword = "2000005";

        int attempts = 3;

        while (attempts > 0) {

            // Enter username
            System.out.print("Enter username: ");
            String username = BSIT.nextLine();

            // Enter password
            System.out.print("Enter password: ");
            String password = BSIT.nextLine();

            // Print stars for each character of password
            System.out.print("Password entered: ");
            for (int i = 0; i < password.length(); i++) {
                System.out.print("*");
            }
            System.out.println();

            // Validate login
            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login successful! Welcome " + username);
                break;
            } 
            else {
                attempts--;
                System.out.println("Wrong username or password.");
                System.out.println("Attempts remaining: " + attempts);
            }
        }

        if (attempts == 0) {
            System.out.println("Access denied! Too many failed attempts.");
        }

        BSIT.close();
    }
}
