import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Please Enter Your Number: ");

        if(sc.hasNextInt()) {
            int num = sc.nextInt();
            if (num % 2 == 0) {
                System.out.println("Entered Number is Even!");
            } else {
                System.out.println("Entered Number is Odd!");
            }
        }
            else{
                System.out.println("Please enter a valid Input! (Should be Integer!)");
            }
            sc.close();
        }

    }


