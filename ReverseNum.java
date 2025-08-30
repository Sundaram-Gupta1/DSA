package MathsCode;

import java.util.Scanner;

public class ReverseNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        while( a > 0){
            int dig = a % 10;
            a = a / 10;
            System.out.println(dig);
        }
    }
}
