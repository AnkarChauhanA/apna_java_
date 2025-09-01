package Patterns;

public class DiamondPattern {
    public static void printPattern(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop for space
            for(int j =1; j<=n-i; j++){
                System.out.print(" ");
            }
            //inner lop for *
            for(int j=1; j<=2*(i)-1; j++){
                System.out.print(i);
            }
            System.out.println();
        }
        //outer loop for below
        for(int i=n; i>=1; i--){
            //inner loop for space
            for(int j =1; j<=n-i; j++){
                System.out.print(" ");
            }
            //inner lop for *
            for(int j=1; j<=2*(i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPattern(10);
    }
}
