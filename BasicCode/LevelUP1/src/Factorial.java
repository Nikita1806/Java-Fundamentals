import java.util.Scanner;
import java.math.BigInteger;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome To Factorial Calculator: )");
        System.out.print("Enter The Number: ");
        long num = sc.nextLong();

        long i = 1;
        BigInteger mul = BigInteger.ONE;
        while(i <= num){
          mul = mul.multiply(BigInteger.valueOf(i));
          i++;
        }
        System.out.print("Factorial of Given Number: " + mul);
    }
}
