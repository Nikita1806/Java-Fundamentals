import java.util.Scanner;
public class SumAllOddNo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Odd Number Summer");
        System.out.print("Enter The Number: ");
        int num = input.nextInt();

        int sum = 0;
        int i = 1;
        while(i <= num) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
            i++;
        }
            System.out.print("Sum of Odd Numbers till " + num + " : " + sum);
    }
}
