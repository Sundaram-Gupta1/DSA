package MathsCode;

import java.util.Scanner;

public class DigitOfNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: "); // 👈 Prompting user for input
        int n = s.nextInt();

        int nod = 0; // number of digits
        int temp = n;

        // Step 1: Count number of digits
        while(temp != 0){
            temp = temp / 10;
            nod++;
        }

        // Step 2: Calculate divisor
        int div = (int)Math.pow(10, nod - 1);

        // Step 3: Print digits one by one
        System.out.println("Digits are:");
        while(div != 0){
            int q = n / div;      // Get the leftmost digit
            System.out.println(q); // Print it
            n = n % div;         // Remove that digit from the number
            div = div / 10;      // Reduce divisor
        }
    }
}
