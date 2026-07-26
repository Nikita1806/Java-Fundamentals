import java.util.Scanner;
public class SumAverage2Darray {
    public static void main(String[] args) {
        System.out.println("Welcome to Sum and Average of 2D Array:) ");
        Scanner sc = new Scanner(System.in);

        int[][] theArray = ArrayUtility.input2Darray();
        long sum = sumation(theArray);
        double avg = average(theArray);
        System.out.println("The Sum of Array: " + sum + "\n and The Average of Array: " + avg);

    }

    public static long sumation(int[][] numArr){
          long sum = 0;
          int i = 0;
          while(i<numArr.length){
              int j = 0;
              while(j<numArr[i].length){
                  sum = sum + numArr[i][j];
                  j++;
              }
              i++;
          }
        return sum;
    }

    public static double average(int[][] numArr){
        if(numArr.length == 0){
            return 0;
        }
        int rows = numArr.length;
        int cols = numArr[0].length;
        double size = rows * cols;
        return sumation(numArr)/size;
    }
}
