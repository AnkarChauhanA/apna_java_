package Patterns;

public class NumberPyramid {
    public static void  printPattern(int n ){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop for space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }

            //inner loop for numbers
            for(int j=1; j<=i; j++){
                System.out.print( i + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPattern(5);
    }
}
