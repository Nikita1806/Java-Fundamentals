import java.util.Scanner;
public class SumOfDigitsOfANumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome:) ");
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();
        System.out.print("Sum Of Digits: " + sumOfDigits(n));

    }

    public static int sumOfDigits(int num){
        int sum = 0;
        while(num>0){
            sum = sum + (num % 10);
            num = num/10;
        }
        return sum;
    }
}
