import java.util.Scanner;
public class ArrayUtility {              // Class  which has been called
    public static int[] inputArray() {    // method which has been called
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Array: ");
        int size = sc.nextInt();           //Array Size
        int[] arr = new int[size];
        //float sum = 0;

        int i = 0;
        while (i < size) {
            System.out.print("Please enter Element no. " + (i+1) + ": ");
            arr[i] = sc.nextInt();      //input each element
            i++;
        }
        return arr;
    }

    public static int[][] input2Darray() {
        Scanner input =  new Scanner(System.in);
        System.out.print("Enter the number of Rows: ");
        int rows = input.nextInt();
        System.out.print("Enter the number of Columns: ");
        int columns = input.nextInt();
        int[][] numArray = new int[rows][columns];

        int i = 0;
        while(i < rows){
            int j = 0;
            while(j<columns) {
                System.out.print("Please enter Element of row: " + (i+1) + " ,Column: " + (j + 1) + " : ");
                numArray[i][j] = input.nextInt();
                j++;
            }
            i++;
            }

        return numArray;
        }

    }

