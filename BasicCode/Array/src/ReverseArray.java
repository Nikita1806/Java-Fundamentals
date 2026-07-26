import java.util.Scanner;
public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Array Reversal :)");

        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter Element no. " + (i + 1) + " : ");
            arr[i] = sc.nextInt();
        }

        int[] reversed = reverseArray(arr, size);

        System.out.println("Here is Your Reversed Array: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i] + " ");
        }
    }

    public static int[] reverseArray(int[] arr, int size) {
         int i = 0;
         while(i < arr.length/2 ){
             int swap = arr[i];
             arr[i] = arr[(size - 1) - i];
             arr[(size - 1) - i] = swap;
             i++;
        }
        return arr;
    }
}