package Patterns;

public class PalindromicNumber {
    public static  void printPattern(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop for space
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            //inner loop for descending numbers
            for(int j=i; j>=1; j--){
                System.out.print(j + " ");
            }
            //inner loop for ascending
            for(int j=2; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPattern(5);
    }
}
