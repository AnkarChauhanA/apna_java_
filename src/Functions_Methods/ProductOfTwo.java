package Functions_Methods;

import java.util.Scanner;

public class ProductOfTwo {
    public static int multiply(int a , int b){
        int result =a+b;
//        System.out.println(" peoduct of a and b  is : " + result);
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first number  : ");
        int num1= input.nextInt();
        System.out.println("enter the second number : ");
        int num2 = input.nextInt();
        System.out.println("multiplication is "+ multiply(num1, num2));

    }
}
