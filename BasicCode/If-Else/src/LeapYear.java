import java.util.Scanner;
public class LeapYear {
    public static void main( String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome To Leap Year Checker :) ");
        System.out.print("Enter Year To Check: ");

        if(sc.hasNextInt()){
            int year = sc.nextInt();
            if(year<0){
                System.out.println("Invalid Input! Year Cannot Be Negative. ");
                return;
            }
            if((year%4 == 0 && year%100 != 0) || (year%400 == 0)){
                System.out.println(year + " is a Leap Year!");
            }else{
                System.out.println(year + " is NOT a Leap Year.");
            }
        }else{
            System.out.println("Please Enter a valid input (Should be a 4 digit positive integer.)");
        }
    }
}
