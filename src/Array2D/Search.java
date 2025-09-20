package Array2D;

import java.util.Scanner;

public class Search {
    public static  boolean SearchElement(int[][] numbers, int key){
        int n=numbers.length;
        int m=numbers[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(numbers[i][j] == key){
                    System.out.println("key found at " + "(" + i + "," + j + ")");
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] array=new int[3][3];
        Scanner input =new Scanner(System.in);
        for(int i=0; i<array.length; i++){
            for(int j=0; j<array[0].length; j++){
                array[i][j]=input.nextInt();
            }
        }
        SearchElement(array,4);
        for(int i=0; i<array.length; i++){
            for(int j=0; j<array[0].length; j++){
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }
}
