package Patterns;

public class InvertedHalfPyramidNum {
    public  static  void printPattern(int n){
        //outer loop
        for(int i=0; i<=n; i++){
            //inner loop
            for(int j =1; j<=n-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPattern(5);
    }
}
