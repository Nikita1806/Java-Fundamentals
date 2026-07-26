import java.util.Scanner;
public class SearchAnElement2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Element Finder in 2D Array:) ");
        int[][] numArr =  ArrayUtility.input2Darray();
        System.out.print("Now enter the Number you want to search: ");
        int num = input.nextInt();

        boolean isFound = search(numArr, num);
          if(isFound){
              System.out.println("Your number was Found. ");
          }else{
              System.out.println("Your number was NOT Found. ");
          }

    }

    public static boolean search(int[][] numArr, int num){
           int i = 0;
           while(i < numArr.length){
               int j = 0;
               while(j < numArr[i].length) {
                   if (numArr[i][j] == num) {
                       return true;
                   }
                   j++;
               }
                   i++;
               }
        return false;
    }

}
