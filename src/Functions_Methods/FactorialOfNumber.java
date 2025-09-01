package Functions_Methods;

import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class FactorialOfNumber {
     static int factorial(int num){
        int factorial = 1;
        for(int i=1; i<=num; i++){
            factorial *=i;
        }
        return factorial;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" eneter the number  : ");
        int num = input.nextInt();
        System.out.println("factoal of " + num + " is "  +factorial(num));
    }
}
