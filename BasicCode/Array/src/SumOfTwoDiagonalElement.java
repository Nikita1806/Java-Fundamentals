public class SumOfTwoDiagonalElement {
    public static void main(String[] args) {
        int[][] ogArray = ArrayUtility.input2Darray();
        long sum = sumOfDiagonals(ogArray);
        System.out.print("The sum of Two Diagonal Element of Given Array: " + sum);
    }

    public static long sumOfDiagonals(int[][] numArr){
        long leftSum = sumOfLeftDiagonals(numArr);
        long rightSum = sumOfRightDiagonals(numArr);
        long sum = leftSum + rightSum;
        if(numArr.length % 2 != 0){
            int ind = numArr.length / 2;
            sum = sum - numArr[ind][ind];;

        }
        return sum;
    }

    public static long sumOfLeftDiagonals(int[][] numArr){
        long sum = 0;
        int i = 0;
        while(i < numArr.length){
            sum = sum + numArr[i][i];
            i++;
        }
        return sum;
    }

    public static long sumOfRightDiagonals(int[][] numArr){
        long sum = 0;
        int i = 0;
        while(i < numArr.length){
            int col = (numArr.length - 1) - i;
            sum = sum + numArr[i][col];
            i++;
        }
        return sum;
    }
}
