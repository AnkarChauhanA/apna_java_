package Functions_Methods;

import java.util.Scanner;

public class SomOfDigits {
    public static int sumOfSeries(int num){
        int sum =0;
        while(num > 0){
            int lastdigit= num% 10;
            sum +=lastdigit;
            num/=10;
        }
        return  sum;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number : ");
        int num = input.nextInt();
        int sum = sumOfSeries(num);
        System.out.println(" sum of the series number is" + sum);
    }
}
