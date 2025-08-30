package MathsCode;

import java.util.Scanner;

public class PrintAllPrime {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter lower bound: ");
        int low = s.nextInt();

        System.out.print("Enter upper bound: ");
        int high = s.nextInt();

        for(int n = low; n <= high; n++) {

            if (n < 2) continue;  // 🔸 skip numbers less than 2

            boolean isPrime = true;

            for(int div = 2; div * div <= n; div++) {
                if(n % div == 0) {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime) {
                System.out.println(n);
            }
        }
    }
}
