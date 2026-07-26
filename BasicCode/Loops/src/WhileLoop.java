import java.util.Scanner;
public class WhileLoop {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int i = 0;
        while(i<5){
            int inp = sc.nextInt();
            System.out.println("Number is : " + inp);
            i++;
        }
    }
}
