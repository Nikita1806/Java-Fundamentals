import java.util.Scanner;
public class SwapingTwoNum {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Swapping Station\n");

        System.out.print("Enter First Number: ");
        int a = input.nextInt();

        System.out.print("Enter Second Number: ");
        int b = input.nextInt();

        System.out.print("Enter Third Number: ");
        int c = input.nextInt();


        int x = a;
        a = b;
        b = c;
        c = x;

        System.out.println("New First Number: " + a);
        System.out.println("New Second Number: " + b);
        System.out.println("New Third Number: " + c);

    }
}
