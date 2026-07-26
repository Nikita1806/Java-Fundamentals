import java.util.Scanner;
public class UserInput {
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        System.out.println("Please Tell Me Your Name: ");
        String name = input.nextLine();
        System.out.println("Hello " + name + "!");
        System.out.println("Also Tell Me Your Age " + name + " :");
        int age = input.nextInt();
        System.out.println(name + "'s Age : " + age);

    }
}
