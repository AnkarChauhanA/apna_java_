package Functions_Methods;

import java.util.Scanner;

public class BinomialCoffecient {
    public static int factorial(int num){
        int factorial = 1;
        for(int i=1; i<=num; i++){
            factorial *=i;
        }
        return  factorial;
    }
    public static  int coffectient(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_n_r = factorial(n-r);
        int coffis = fact_n / (fact_r * fact_n_r);
        return coffis;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the n");
        int n = input.nextInt();
        System.out.println("enter the r");
        int r= input.nextInt();

        System.out.println("co effecient  is " +coffectient(n, r));
    }
}
