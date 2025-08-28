package LoopsControll;

import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        System.out.println("plz enter the number you want to add ");
        Scanner input =new Scanner(System.in);
        int num =input.nextInt();
        int sum =0;
        int i=0;
        while(i<=num){
            sum +=i;
            i++;
        }
        System.out.println("sum of the n natural numbers are " + sum );
    }
}
