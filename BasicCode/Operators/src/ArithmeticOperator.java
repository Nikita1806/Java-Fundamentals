import java.util.Scanner;
public class ArithmeticOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        double a = input.nextDouble();

        System.out.println("Enter Second Number: ");
        double b = input.nextDouble();

        System.out.println("Addition: " + (a+b));
        System.out.println("Substraction: " + (a-b));
        System.out.println("Multiple: " + (a*b));
        System.out.println("Division: " + (a/b));
        System.out.println("Modulus: " + (a%b));

    }
}
