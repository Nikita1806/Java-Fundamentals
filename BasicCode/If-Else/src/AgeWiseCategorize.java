import java.util.Scanner;
public class AgeWiseCategorize {
    public static void main( String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Welcome to Age Categorizer: ");

        int age;

        System.out.print("Please Enter Your Age : ");
        if(sc.hasNextInt()){
            age = sc.nextInt();
        }else{
            System.out.print("Please enter a Valid Input! ");
            return;
        }

        if(age>60){
            System.out.println("You are Senior. ");
        }else if(age > 18 && age <= 60){
            System.out.println("You are Adult. ");
        }else if(age>13 && age <= 18){
            System.out.println("You are Teen. ");
        }else{
            System.out.println("You are Child:) ");
        }

    }
}
