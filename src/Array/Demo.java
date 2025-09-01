package Array;

import java.util.Scanner;

public class Demo {
    public static  void referenceArr(int[] arr){
        for(int  i=0; i<arr.length; i++){
            arr[i]=99;

        }
    }
    public static void main(String[] args) {
        int[] marks= new int[50];
        Scanner input = new Scanner(System.in);
        marks[0]=1;
        marks[1]=2;
        marks[2]=3;


        referenceArr(marks);
        System.out.println(marks[10]);
    }
}
