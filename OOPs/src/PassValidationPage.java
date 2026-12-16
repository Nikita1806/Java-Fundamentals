import java.util.Scanner;
public class PassValidationPage{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // REGISTRATION

        System.out.println("===== USER REGISTRATION =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Email ID: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        // Creating user object
        Users user1 = new Users(username, email, password);

        if (!user1.isRegistered()) {
            System.out.println("Registration failed!");
            sc.close();
            return;
        }

        System.out.println("\nRegistration Successful!");

        System.out.println("Username: " + user1.getUsername());
        System.out.println("Email: " + user1.getEmail());

        // LOGIN

        System.out.println("\n===== USER LOGIN =====");

        System.out.print("Enter password: ");
        String enteredPassword = sc.nextLine();

        if (user1.verifyPassword(enteredPassword)) {
            System.out.println("Login Successful!");
            System.out.println("Welcome, " + user1.getUsername());
        } else {
            System.out.println("Incorrect Password!");
        }

        sc.close();
    }
}


class Users {

    private String username;
    private String email;
    private String password;

    private boolean registered = false;

    // Constructor
    Users(String username, String email, String password) {

        this.username = username;
        this.email = email;

        setPassword(password);
    }

    // Setter for Username
    public void setUsername(String username) {
        this.username = username;
    }

    // Getter for Username
    public String getUsername() {
        return this.username;
    }

    // Setter for Email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for Email
    public String getEmail() {
        return this.email;
    }

    // Setter for Password
    public void setPassword(String password) {

        if (password != null && password.length() >= 8) {

            this.password = password;
            this.registered = true;

        } else {

            System.out.println("Password must contain at least 8 characters!");
        }
    }

    // No getter for password

    // Check Registration Status
    public boolean isRegistered() {
        return registered;
    }

    // Password Verification
    public boolean verifyPassword(String enteredPassword) {

        return this.password != null &&
                this.password.equals(enteredPassword);
    }
}
