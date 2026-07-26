import java.util.Scanner;
public class LCMofTwoNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to LCM Calculator: ");
        System.out.print("Enter The First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter The Second Number: ");
        int b = sc.nextInt();
        System.out.print("LCM IS: " + lcm(a,b));

    }
    /*public static int lcmMe(int num1,int num2) {
        int i = 1;
        int result = 0;
        while (i <= num1*num2) {
            if ((i % num1 == 0) && (i % num2 == 0)) {
                result = i;
                break;
            }
            i++;
        }
        return result;
    }*/


    public static int lcm(int num1, int num2){
        int i = 1;
        while(true){
            int factor = num1 * i;
            if (factor % num2 == 0){
                return factor;
            }
            i++;
        }
    }
}

