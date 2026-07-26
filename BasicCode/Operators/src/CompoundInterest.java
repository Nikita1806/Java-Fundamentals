import java.util.Scanner;
public class CompoundInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principle: ");
        double p = input.nextDouble();

        System.out.print("Enter Rate: ");
        double r = input.nextDouble();

        System.out.print("Enter Time: ");
        double t = input.nextDouble();

        double ci = p * Math.pow((1+r/100),t);

        System.out.print("Compound Interest: " + ci);

    }
}
