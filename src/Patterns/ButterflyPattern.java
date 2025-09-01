package Patterns;

public class ButterflyPattern {
    public static void printPattern(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop for *
            for(int j =1; j<=i; j++){
                System.out.print("*");
            }
            //inner loop for space
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //inner loop for *
            for(int j =1; j <=i; j++){
                System.out.print("*");
            }
        System.out.println();
        }
        //second half
        for(int i=n; i>=1; i--){
            //inner loop for *
            for(int j =1; j<=i; j++){
                System.out.print("*");
            }
            //inner loop for space
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //inner loop for *
            for(int j =1; j <=i; j++){
                System.out.print("*");

            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPattern(4);
    }
}
