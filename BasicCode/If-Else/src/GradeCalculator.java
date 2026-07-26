import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome To Grade Calculator :) ");
        System.out.println("Enter Your Marks in Following Subjects (Out Of 100): ");

        float maths, java1, stats, dsa, french;

        System.out.print("Maths : ");
        if(sc.hasNextFloat()){
            maths = sc.nextFloat();
        }else{
            System.out.println("Please input a valid input! (Numeric Value)");
            return;
        }

        System.out.print("Java:  ");
        if(sc.hasNextFloat()){
            java1 = sc.nextFloat();
        }else{
            System.out.println("Please input a valid input! (Numeric Value)");
            return;
        }

        System.out.print("Statistics : ");
        if(sc.hasNextFloat()){
            stats = sc.nextFloat();
        }else{
            System.out.println("Please input a valid input! (Numeric Value)");
            return;
        }

        System.out.print("DSA : ");
        if(sc.hasNextFloat()){
            dsa = sc.nextFloat();
        }else{
            System.out.println("Please input a valid input! (Numeric Value)");
            return;
        }

        System.out.print("French Language : ");
        if(sc.hasNextFloat()){
            french = sc.nextFloat();
        }else{
            System.out.println("Please input a valid input! (Numeric Value)");
            return;
        }

        float tP = ((maths + java1 + stats + dsa + french)/500)*100 ;

        System.out.println("Your Percentage: " + tP);

        if(tP>90){
            System.out.println("You Got Grade A! ");
        }else if(tP>75){
            System.out.println("You Got Grade B! ");
        }else if(tP>60){
            System.out.println("You Got Grade C! ");
        }else if(tP>40){
            System.out.println("You Got Grade D! ");
        }else{
            System.out.println("You Got Grade F :( ");
        }


    }

}
