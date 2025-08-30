package MathsCode;

import java.util.Scanner;

public class GradingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a > 90){
            System.out.println("excellent");
        } else if (a > 80) {
            System.out.println("good");
        } else if (a > 70) {
            System.out.println("fair");
        } else if (a > 60) {
            System.out.println("meets expectations");
        }else {
            System.out.println("below expectations");
        }
    }
}
