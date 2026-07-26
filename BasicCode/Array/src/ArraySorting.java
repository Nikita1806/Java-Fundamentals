import java.util.Scanner;
public class ArraySorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Array Sorting Check Post:) ");

        System.out.print("Enter the Size of Array: ");
        int size = sc.nextInt();
        int[] array = new int[size];
        int i = 0;
        while (i < size) {
            System.out.print("Enter Element no. " + (i + 1) + " : ");
            array[i] = sc.nextInt();
            i++;
        }

        boolean ascending = isIncreasing(array);
        boolean descending = isDecreasing(array);
        if(ascending || descending) {
            System.out.println("Your array is sorted.");
        }else{
            System.out.println("Your array is NOT sorted.");
        }

    }

       public static boolean isIncreasing(int[] array){
            int i = 1;
            while(i < array.length) {
                if (array[i] < array[i - 1]) {
                    return false;
                }
                i++;
            }
            return true;
        }

        public static boolean isDecreasing(int[] array){
            int i = 1;
            while(i < array.length){
                if (array[i] > array[i-1]){
                    return false;
                }
                i++;
            }
            return true;
        }
    }


