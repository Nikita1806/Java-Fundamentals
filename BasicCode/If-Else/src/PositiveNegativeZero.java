import java.util.Scanner;
public class PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);   // Open Resources + Connection to the Keyboard

        System.out.print("Enter Your Number: ");

        if(input.hasNextFloat()) {             //check kro input float hai ya nhi - bina crash kiye
            float num = input.nextFloat();
            if (num > 0) {
                System.out.println("Entered number is Positive.");
            } else if (num < 0) {
                System.out.println("Entered number is Negative.");
            } else {
                System.out.println("Entered number is Zero or Non-Negative or Non-Positive");
            }
        }else{
            System.out.println("Please Enter a Valid Input(Should be Numeric). ");
        }
        input.close();  //Closes Resources + You can't take input again
    }
}
