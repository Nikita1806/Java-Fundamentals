import java.util.Scanner;
public class ReverseTheNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Reverse The Digits:) ");
        System.out.print("Please enter the number: ");
        int num = input.nextInt();
        int reverse = reverse(num);
        System.out.println("Reverse of your Number is " + reverse) ;
    }

    public static int reverse(int num){
        int newNum = 0;
        while(num>0){
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /= 10;
        }
        return newNum;
    }

}
