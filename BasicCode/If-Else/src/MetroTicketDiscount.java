import java.util.Scanner;
public class MetroTicketDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Delhi Metro Mein Aapka Swagat Hai!");

        System.out.print("Enter Your Gender (F or M): ");
        String gen = input.nextLine();

        if (gen.equals("M")){
            System.out.println("Please Enter Your Age: ");
             int age = input.nextInt();

             if ( age >= 60){
                 System.out.println("Wow You Got 15% SeniorCitizen Discount!");
             } else if (age > 5 &&  age < 60) {
                 System.out.println("Sorry You'll not get any Discount! Earn That Bitch!");
             }else {
                 System.out.println("Aww..Your Ticket is FREE Cutiee!");
             }
        }
        else {
            System.out.println("Please Enter Your Age: ");
            int age = input.nextInt();

            if ( age >= 60){
                System.out.println("Wow You Got 15% SeniorCitizen Discount!");
            } else if (age > 5 &&  age < 60) {
                System.out.println("Hey Girl, You'll get 20% Discount! You Have Earn That Bitch!");
            }else {
                System.out.println("Aww..Your Ticket is FREE Cutiee!");
            }
        }
        System.out.println("Have A Noicee Day!");
        }
    }

