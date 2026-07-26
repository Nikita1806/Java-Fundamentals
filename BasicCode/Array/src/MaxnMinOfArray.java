import java.util.Scanner;
public class MaxnMinOfArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Max and Min Finder: ");

        System.out.print("Enter the Number of Elements in Array: ");
        int size = input.nextInt();
        int[] arr = new int[size];

        int i = 0;
        while (i < size) {
            System.out.print("Enter Element No. " + (i + 1) + " : ");
            arr[i] = input.nextInt();
            i++;
        }

        if (size == 0) {
            System.out.println("No Max or Min value as Array size is Zero.");
        } else {
            int[] result = maxNminNum(arr, size);
            System.out.println("Minimum Element: " + result[1]);
            System.out.println("Maximum Element: " + result[0]);
        }
    }

      public static int[] maxNminNum(int[] arr, int size){
         int max = Integer.MIN_VALUE;
         int min = Integer.MAX_VALUE;

             for (int i = 0; i < size; i++) {
                 if (arr[i] > max) {
                     max = arr[i];
                 }
                 if (arr[i] < min) {
                     min = arr[i];
                 }
             }

        return new int[] {max, min};
    }
}
