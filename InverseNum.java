package MathsCode;

import java.util.Scanner;

public class InverseNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int rev = 0;
        while (a != 0) {
            int digit = a % 10;          // Get last digit
            rev = rev * 10 + digit;      // Append to reverse
            a = a / 10;                  // Remove last digit
        }
        System.out.println(rev);
    }
}
