import java.util.Scanner;
public class DeletingAnElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Deleting An Element From Array:) ");

        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        int i = 0;
        while (i < size) {
            System.out.print("Enter Element no. " + (i+1) + " : ");
            arr[i] = sc.nextInt();
            i++;
        }

        System.out.print("Now, Enter the Number you want to delete: ");
        int numToDelete = sc.nextInt();

        int[] newArr = deleteElement(arr, size, numToDelete);
        System.out.println("Here is Your New Array: ");
        for(int j = 0; j < newArr.length; j++){
            System.out.print(newArr[j]+ " ");
        }

    }

    public static int[] deleteElement(int[] arr, int size, int numToDelete) {
        int occ = 0;
        for (int i = 0; i < arr.length; i++) {
            if (numToDelete == arr[i]) {
                occ = occ + 1;
            }
        }

        if (occ == 0) {
            return arr;
        }

        int newSize = arr.length - occ;
        int[] newArr = new int[newSize];

        int k = 0;
        for(int j = 0; j < arr.length; j++) {
            if (arr[j] != numToDelete) {
                newArr[k] = arr[j];
                k++;
            }
        }
            return newArr;
        }

}



