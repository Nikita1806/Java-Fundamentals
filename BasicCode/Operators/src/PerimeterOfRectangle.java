import java.util.Scanner;
public class PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter The Length: ");
        double a = input.nextDouble();

        System.out.print("Enter The Breath: ");
        double b = input.nextDouble();

        double perimeter = 2*(a+b);

        System.out.println("Perimeter Of Rectangle: " + perimeter);
        
    }
}
