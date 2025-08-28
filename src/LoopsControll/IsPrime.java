package LoopsControll;

import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = input.nextInt();
        boolean isPrime=true;
        if(num == 2){
            System.out.println("it is prime number");
        }else{
            for(int i=2; i<=num-1; i++){
                if(num % i == 0){
                    isPrime = false;
                }
            }
            if(isPrime == true){
                System.out.println(num + " is a prime number");
            }else{
                System.out.println(num + " is not a prime number");
            }
        }

    }
}
