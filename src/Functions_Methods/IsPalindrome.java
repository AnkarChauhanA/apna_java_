package Functions_Methods;

import java.util.Scanner;

public class IsPalindrome {
    public static  int checkPalindrome(int num){
        int newNo =0;
        while(num > 0){
            int lastNo = num % 10;
            newNo =newNo * 10 + lastNo;
            num /=10;
        }
       return newNo;
    }
    public static void main(String[] args) {
        System.out.println("enter the number  ");
        Scanner input = new Scanner (System.in);
        int num = input.nextInt();
        int palin = checkPalindrome(num);
        if(palin== num){
            System.out.println(" palindrom enumber ");
        }else{
            System.out.println("NOT PALINDROME : ");
        }

    }
}
