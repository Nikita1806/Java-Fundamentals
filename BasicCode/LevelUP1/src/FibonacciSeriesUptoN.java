import java.util.Scanner;
public class FibonacciSeriesUptoN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Finding Fibonacci Series:) ");
        System.out.print("Please Enter the Number : ");
        int num = input.nextInt();
        System.out.println("Here is the Fibonacci Series Upto " + num);
        printFibonacci(num);
    }

    public static void printFibonacci(int num) {
       if(num < 0)  return;
       if (num == 0) return;
       System.out.print("0 ");
       System.out.print("1 ");

       int first = 0, second = 1;
       while(first + second <= num){
           int third = first + second;
           System.out.print(third + " ");
           first = second;
           second = third;
       }
    }
}
