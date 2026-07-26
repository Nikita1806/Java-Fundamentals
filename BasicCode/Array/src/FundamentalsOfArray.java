public class FundamentalsOfArray {
    public static void main(String[] args) {
        int[] myArray = new int[8];
        myArray[0] = 3;
        myArray[2] = 34;
        myArray[4] = 89;
        myArray[6] = 123;
        myArray[5] = 18;
        myArray[1] = 24;
        myArray[3] = 23;
        myArray[7] = 76;

        int index = 0;
        while(index < myArray.length){
            System.out.println(myArray[index]);
            index++;
        }
    }
}
