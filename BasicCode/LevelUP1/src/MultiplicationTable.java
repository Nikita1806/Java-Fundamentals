import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Multiplication Table Calculator:) ");
        System.out.print("Enter The Number: ");
        int n = sc.nextInt();
        printMultiplicationTable(n);

    }

        public static void printMultiplicationTable(int num){
            int mul;
            int i = 1;
            while (i < 11) {
                mul = num * i;
                System.out.println(num + " * " + i + " = " + mul);
                i++;
            }
        }
    }

