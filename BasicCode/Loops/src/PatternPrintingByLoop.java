import java.util.Scanner;
public class PatternPrintingByLoop {
    public static void main(String[] args) {
       starPatternStraight();
       starPatternReverse();
    }

    public static void starPatternStraight(){
        int i = 0;
        while(i<5){
            System.out.print("*");
            int j = 0;
            while(j<i){
                System.out.print(" *");
                j++;
            }
           System.out.println();
            i++;
        }
    }

    public static void starPatternReverse(){
        int k = 4;
        while(k>0){
            System.out.print("*");
            int l = 1;
            while(l<k){
                System.out.print(" *");
                l++;
            }
            System.out.println();
            k--;
        }
    }


}
