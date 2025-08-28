package LoopsControll;

import java.sql.SQLOutput;
import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        int num =5;
        int i=2;
        while(i < 100){
            if(num % i == 0){
                System.out.println("this is prime number");
            }
            i++;
        }
    }
}
