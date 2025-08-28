package Conditional_statement;

import java.util.Scanner;

public class NegativeOrPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number");
        int num=input.nextInt();
        if(num >= 0){
            System.out.println(num + " is positive");
        }else{
            System.out.println(num + " is negative numbeer..");
        }
    }
}
