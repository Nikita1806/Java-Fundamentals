import java.util.Scanner;
public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Height Of Triangle: ");
        double a = input.nextDouble();

        System.out.print("Enter Breath Of Triangle: ");
        double b = input.nextDouble();

        double area = (0.5)*(a*b);

        System.out.println("Area Of Triangle: " + area);

    }
}
