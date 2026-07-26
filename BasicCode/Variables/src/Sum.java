import java.util.Scanner;
public class Sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Number : ");
        int firstNum = input.nextInt();

        System.out.print("Enter Second Number : ");
        int secondNum = input.nextInt();

        int sum = firstNum + secondNum;

        System.out.println("Sum of these two numbers = " + sum );
    }
}
