package Patterns;

public class InvertedRoatedHalf {
    public static void printPatterns(int n){
        for(int i=1; i<=n; i++){
            //inner print spaces
            for(int j =1; j<=n-i; j++){
                System.out.print("  ");
            }
            //inner loop prints *
            for(int j=1; j<=i; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPatterns(40);
    }
}
