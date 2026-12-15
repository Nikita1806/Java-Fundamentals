import java.util.Scanner;
public class GettersSetters {
    public static void main(String[] args) {
        Scanner sc  =  new Scanner(System.in);

        //Registering a user
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Email Id: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        User user1 = new User(username, email, password);
    }

}

class User {
    private String username;
    private String email;
    private String password;

    //Constructor
    User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        setPassword(password);
    }

    //Setter for Username
    public void setUsername(String username){
        this.username = username;
    }

    //Getter for Username
    public String getUsername(){
        return this.username;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    //Setter for password
    public void setPassword(String password){

        if(password != null && password.length() >= 8) {
            this.password = password;
            System.out.println("Password updated successfully!");
        }else{
            System.out.println("Password must contain at least 8 characters!");
        }
    }

    //There will be No getter for Password as we dont wanna GIVE password directly

    //Password Verification Method
    public boolean verifyPassword(String enteredPassword){
       return this.password.equals(enteredPassword);
    }
}