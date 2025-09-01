package Patterns;

import java.util.Scanner;

public class Hollow_rectangle {
    public static  void printPattern(int rows, int cols ){
        for(int i=1; i<=rows; i++){
            for(int j =1; j<=cols; j++){
                if(rows == 1 || rows ==rows & cols ==1 || cols==cols){
                    System.out.print(" * ");
                }else{
                    System.out.print(" ");
                }
                System.out.println();
            }
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the no of rows");
        int rows = input.nextInt();
        System.out.println("enter the no. of columns : ");
        int cols = input.nextInt();
        printPattern(rows, cols);

    }
}
