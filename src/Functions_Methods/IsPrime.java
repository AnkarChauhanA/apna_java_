package Functions_Methods;

import java.util.Scanner;

public class IsPrime {
    public static boolean isPrimeNot(int n){
        if(n ==2){
            return true;
        }else{
            for(int i=2; i<=Math.sqrt(n); i++){
                if(n % i == 0){
                    return false;
                }
            }
        }

        return true;
    }
    public static  void primesInRange(int n){
        for(int i=2; i<=n; i++){
            if(isPrimeNot(i)){
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
        System.out.println("enter the number  : ");
        int n = input.nextInt();
        primesInRange(n);
    }
}
