import java.util.Scanner;
public class PrimeOrNot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Prime Or Not:) ");

        System.out.print("Enter the Number: ");
        int n = input.nextInt();

        /*
        // METHOD 1: USING A COUNTER
        int count = 0;
        for(int i = 1; i <= n ; i++) {
            if (n % i == 0) {
                count++;
            }
        }

        if (count == 2){                          //A prime num has exactly 2 factors..so count == 2.
                System.out.println(n + " is a prime number.");
            }
            else{
                System.out.println(n + " is not a prime number.");
            }
        }
    }
     */


        //METHOD 2: USING break (WITHOUT A BOOLEAN FLAG)
        /*
        int i;
        for (i = 2; i < n; i++) {          // if the loop completes without finding a divisor, the num is prime.
            if (n % i == 0) {
                break;
            }
        }

        if (i == n) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }

      }
    }
*/

        //METHOD 3: USING ROOT OPTIMIZATION
/*
        boolean prime = true;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }
        if (n <= 1) {
            prime = false;
        }

        if (prime) {
            System.out.println("Prime");
        } else {
            System.out.println(" Not Prime");
        }
    }
}
*/

        //METHOD 4: FLAG VARIABLE

        boolean isPrime = true;

        if (n <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println(" Not Prime");
        }
    }
}