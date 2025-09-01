package Patterns;

import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
       Scanner input= new Scanner(System.in);
        System.out.println("enter how many line to prit : ");
        int num = input.nextInt();
        for(int i=0; i<=num; i++){
            for(int j=0; j<=i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
