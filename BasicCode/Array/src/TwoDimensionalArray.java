public class TwoDimensionalArray {
    public static void main(String[] args) {
        int[][] arr1 = {{}};
        System.out.println(arr1.length);

        int[][] arr2 = {{},{}};
        System.out.println(arr2.length);     //For number of Rows
        System.out.println(arr2[0].length);   //For number of Columns

        int[][] arr3 = {{1,2,3},{4,5},{6,9}};
        System.out.println(arr3.length);
        System.out.println(arr3[0].length);
        System.out.println(arr3[1].length);
        System.out.println(arr3[2].length);

        int i = 0;           //Traversal of 2D Array
        while(i < arr3.length){
            int j = 0;
            while (j < arr3[i].length){
                System.out.print(arr3[i][j] + " ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
