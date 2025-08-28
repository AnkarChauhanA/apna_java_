package LoopsControll;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ReverseNumber {
    public static <Sacnner> void main(String[] args) {
        System.out.println("enter number : ");
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number ");
        int num = input.nextInt();
        int rev = 0;
        while(num >0){
            int lastDigit=num % 10;
            rev =(rev * 10)+lastDigit;
            num = num / 10;

        }
        System.out.println(rev);

        }
}
