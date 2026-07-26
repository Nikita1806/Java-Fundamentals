import java.util.Scanner;
public class EvenOrOddByBitwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number: ");
        int num = sc.nextInt();

        int result = num & 1;
         if (result == 1){
             System.out.println("Number is Odd. ");
         }else{
             System.out.println("Number is Even. ");
         }

    }
}
