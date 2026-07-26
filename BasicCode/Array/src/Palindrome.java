import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Palindrome Check Point: ");

        System.out.print("Enter The Size Of Array: ");
        int size = input.nextInt();

        int[] arr = new int[size];
        int i=0;
        while(i < size){
          System.out.print("Enter the Element no. " + (i+1) + ": ");
          arr[i] = input.nextInt();
          i++;
        }

        boolean ispalindrome = palindrome(arr, size);
        if (ispalindrome) {
            System.out.println("Given Array is Palindrome. ");
        }else{
            System.out.println("Given Array is NOT Palindrome. ");
        }
    }

    public static boolean palindrome(int[] arr, int size) {
        int i = 0;
        while(i < (size/2)) {
            if (arr[i] != arr[(size - 1) - i]) {
                return false;
            }
            i++;
        }
        return true;
    }
}
