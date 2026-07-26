import java.util.Scanner;
public class PalimdromeNumber {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in) ;
        System.out.println("Welcome to Palindrome Number Finder:) ");
        System.out.print("Please Enter Your Number: " );
        int num = sc.nextInt();

        boolean isPalindrome = isPalindrome(num);
        if(isPalindrome){
            System.out.println("Your number is a Palindrome Number." );
        } else {
            System.out.println("Your Number is Not a Palindrome Number." );
        }
    }

    public static boolean isPalindrome(int num){
         int reverse = reverse(num);
         return num == reverse;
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
