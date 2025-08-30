package MathsCode;

import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();

        int dig = 0;
        while( a != 0){
            a = a / 10;
            dig++;
        }
        System.out.println(dig);
    }
}
