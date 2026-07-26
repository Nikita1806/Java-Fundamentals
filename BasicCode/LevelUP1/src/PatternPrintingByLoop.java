import java.util.Scanner;
public class PatternPrintingByLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Pattern Printing By Loops:) ");

        System.out.print("Please Enter the number of Rows: ");
        int rows = input.nextInt();
        printFirstPattern(rows);
        printReverseRightHalfPyramid(rows);
        printLeftHalfPyramid(rows);
    }

    public static void printFirstPattern(int maxRows) {//Right Half Pyramid
        System.out.println("\n Here is Right Half Pyramid: ");
        int rows = 0;
        while (rows < maxRows) {
            System.out.print("* ");
            int i = 0;
            while (i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows++;
        }
    }


    public static void printReverseRightHalfPyramid(int maxRows) {
        System.out.println("\n Here is Reverse Right Half Pyramid: ");
        int rows = maxRows;
        while (rows > 0) {
            int i = 0;
            while (i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }

    public static void printLeftHalfPyramid(int maxRows)  {             //Left half pyramid
        System.out.println("\n Here is Left Half Pyramid: ");
        int rows = maxRows;
        while(rows>0) {
            int j = 0;   // this loop prints spaces
            while (j < rows - 1){
                System.out.print("  ");
                j++;
            }

            int i = 0;   // this loop prints stars
            while (i <= (maxRows - rows)) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
            }
        }
    }
