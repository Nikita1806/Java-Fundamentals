import java.util.Scanner;
public class GCDof2num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to GCD Calculator of Two Numbers: ");

        System.out.print("Enter the First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter the Second Number: ");
        int b = sc.nextInt();

        /*
    //BY EUCLIDEAN ALGORITHM
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        System.out.println("GCD of Two Numbers: " + a);
    }
         */

        //BY BRUTE FORCE//

        int gcd = 1;

        for (int i = Math.min(a, b); i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                gcd = i;
                break;
            }
        }

        System.out.println(gcd);
    }
}

