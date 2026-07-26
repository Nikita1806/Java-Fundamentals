import java.util.Scanner;
public class FunctionCalling {
    public static void main(String[] args) {
        greet();
        float firstNum = readNumber() + 1;
        float secondNum = readNumber() + 1.5f;

        float sum = firstNum + secondNum;
        System.out.println("Sum of the numbers is: " + sum);
    }

    public static void greet(){
        System.out.println("Welcome To Our Mini Calculator: ");
    }

    public static float readNumber() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number: ");
        float number = input.nextFloat();
        return number;
    }



}
