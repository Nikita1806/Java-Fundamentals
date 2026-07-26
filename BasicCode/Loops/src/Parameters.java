import java.util.Scanner;
public class Parameters {
    public static void main(String[] args) {
        int a = number();
        int b = number();
        System.out.print("Sum = " + sumTwoNum(a,b));
    }

    public static int number(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();
        return num;
    }

    public static int sumTwoNum(int first, int second){
        int sum = first + second;
        return sum;
    }
}
