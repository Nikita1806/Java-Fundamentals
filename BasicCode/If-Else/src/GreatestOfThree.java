import java.util.Scanner;
public class GreatestOfThree {
    public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);

       float num1, num2, num3;

       System.out.print("Enter Your First Number: ");
       if(sc.hasNextFloat()) {
           num1 = sc.nextFloat();
       }else{
           System.out.println("Please enter a valid Input!(Should be Numeric.)");
           return;
       }

       System.out.print("Enter Your Second Number: ");
        if(sc.hasNextFloat()) {
            num2 = sc.nextFloat();
        }else{
            System.out.println("Please enter a valid Input!(Should be Numeric.)");
            return;
        }

        System.out.print("Enter Your Third Number: ");
        if(sc.hasNextFloat()) {
            num3 = sc.nextFloat();
        }else{
            System.out.println("Please enter a valid Input!(Should be Numeric.)");
            return;
        }

        if(num1>num2){
               if(num1>num3){
                   System.out.println(num1 + " is Largest among these three numbers.");
               }else {
                   System.out.println(num3 + " is Largest among these three numbers.");
               }
           }else{
               if(num2>num3){
                   System.out.println(num2 + " is Largest among these three numbers.");
               }else{
                   System.out.println(num3 + " is Largest among these three numbers.");
               }
           }
       sc.close();
       }
}
