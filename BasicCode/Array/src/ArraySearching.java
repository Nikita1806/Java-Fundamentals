import java.util.Scanner;
public class ArraySearching {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = {3,8,7,23,18,7,20,30,67};
        System.out.println("Welcome to Array Searching\n");
        System.out.print("Enter the number you want to search: ");
        int num = input.nextInt();

        boolean isFound = isFound(arr,num);
        if (isFound) {
            System.out.println("Your number was found in the array. ");
        }else{
            System.out.println("Your number was NOT found in the array. ");
        }

       /** String[] strArr = new String[2];
        strArr[0] = "My String";

        String[] newStrArr = {"First", "Second", "Third"};
        System.out.println(newStrArr.length);
        System.out.println(strArr.length);**/
    }

    public static boolean isFound(int[] arr, int num){
        int index = 0;
        while(index < arr.length) {
            if (arr[index] == num){
                return true;
            }
            index++;
        }
        return false;
    }
}
