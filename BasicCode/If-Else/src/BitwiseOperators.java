import java.util.Scanner;
public class BitwiseOperators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        long first = input.nextLong();
        System.out.print("Enter Second Number: ");
        long second = input.nextLong();

        long bitAND = first & second;
        System.out.println(first + " & " + second + " = " + bitAND);

        long bitOR = first | second;
        System.out.println(first + " | " + second + " = " + bitOR);

        long bitXOR = first ^ second;
        System.out.println(first + " ^ " + second + " = " + bitXOR);

        long bitNOT1 = ~first;
        System.out.println("NOT on " + first + " = " + bitNOT1);

        long bitNOT2 = ~second;
        System.out.println("NOT on " + second + " = " + bitNOT2);

        long bitLS = first << second;
        System.out.println(first + " << " + second + " = " + bitLS);

        long bitRS = first >> second;
        System.out.println(first + " >> " + second + " = " + bitRS);
    }
}
