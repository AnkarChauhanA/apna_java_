package Conditional_statement;

import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first number");
        int first=input.nextInt();
        System.out.println("enter the second numner : ");
        int second =input.nextInt();
        System.out.println("please enter the third number : ");
        int third =input.nextInt();

        if(first > second && first > third){
            System.out.println(first + " is greater");
        }else if(second > first && second > third){
            System.out.println(second + " is greater");
        }else{
            System.out.println(third + " is grater");
        }
    }
}
