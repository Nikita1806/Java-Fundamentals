import java.util.Scanner;
public class NumberOfOccurences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Occurence Counter: ");
        int[] numArr = ArrayUtility.inputArray();

        System.out.print("Now Enter the Number you want to Search: ");
        int num = sc.nextInt();
        int occurrences = noOfOccurrences(numArr, num);
        System.out.println("Your element was found " + occurrences + " times in the Array.");
    }

    public static int noOfOccurrences(int[] numArr, int num){
        int occ = 0;
        int i = 0;
        while(i < numArr.length){
            if (numArr[i] == num){
                occ++;
            }
            i++;
        }

       return occ;
        }

    }

