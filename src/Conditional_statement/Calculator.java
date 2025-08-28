package Conditional_statement;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter 1 number :");
        int num1 =input.nextInt();
        System.out.println("enter the 2 second number :");
        int num2 =input.nextInt();
        System.out.println("enter the operator");
        char ch=input.next().charAt(0);
        switch (ch){
            case '+' :
                System.out.println("sum is : " + (num1+num2));
                break;
            case '-' :
                System.out.println("subtract is  : "+ (num1-num2));
                break;
            case '*' :
                System.out.println("multiplacation is  : " + num1*num2);
                break;
            default :
                System.out.println("invalid operator");
        }
    }
}
