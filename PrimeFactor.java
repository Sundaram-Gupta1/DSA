package MathsCode;

import java.util.Scanner;

public class PrimeFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        for(int div = 2;div * div <= a; div++){
            while(a % div == 0){
                a = a / div ;
                System.out.println(div);
            }
        }
        if(a != 1){
            System.out.println(a);
        }
    }
}
