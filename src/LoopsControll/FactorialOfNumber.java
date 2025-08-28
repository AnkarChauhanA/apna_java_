package LoopsControll;

import java.util.Scanner;

public class FactorialOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your number : ");
        int num =input.nextInt();
        int factorial = 1;
        for(int i=1; i <=num; i++){

            factorial *=i;
        }
        System.out.println(factorial + " is the factorial of " + num);
    }
}
