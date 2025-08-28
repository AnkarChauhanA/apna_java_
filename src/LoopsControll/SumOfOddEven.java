package LoopsControll;

import java.util.Scanner;

public class SumOfOddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first number");
        int num=input.nextInt();
        int sumOfEven=0;
        int sumOfOdd=0;
        for(int i=0; i<=num; i++){
            if(i % 2 == 0){
                sumOfEven +=i;
            }else if(i % 2 == 1){
                sumOfOdd +=i;
            }else{
                System.out.println("enter the valid number ");
            }
        }
        System.out.println(sumOfEven + " is the sum of even number from 0 to " + num);
        System.out.println(sumOfOdd + " is the sum of odd number from 0 to " + num);
    }
}
