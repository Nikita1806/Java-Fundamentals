public class SumAndAverage {
    public static void main(String[] args) {

        /*
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Sum & Average of an Array:)");
        System.out.print("Enter the Size of Array: ");
        int n = sc.nextInt();           //Array Size
        int[] arr = new int[n];
        float sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Please enter Element no. " + (i + 1) + ": ");
            arr[i] = sc.nextInt();      //input each element
            sum = sum + arr[i];
        }

        float average = sum/n;
        System.out.println("Sum of all the Elements in Array: " + sum);
        System.out.println("Average of all the Elements in Array: " + average);
    }
}
    */

        System.out.println("Welcome to Sum & Average of an Array:)");
        int[] arr = ArrayUtility.inputArray();
        long sumVar = sumMethod(arr);
        double avrg = average(arr);
        System.out.println("Sum of the Elements is: " + sumVar);
        System.out.println("Average of the Elements is: " + avrg);

    }

    public static long sumMethod(int[] arr){
        long sumMethod = 0;
        int i = 0;
        while(i < arr.length) {
            sumMethod = sumMethod + arr[i];
            i++;
        }
     return sumMethod;
    }

    public static double average(int[] arr){
        long sumVar = sumMethod(arr);
        return (double) (sumVar/arr.length) ;
    }
}

