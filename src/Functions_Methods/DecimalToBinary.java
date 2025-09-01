package Functions_Methods;

import java.util.Scanner;

public class DecimalToBinary {
    public static  int  binaryToDecimal(int num){
        int binaryNo =0;
        int pow = 0;
        while(num >0){
            int rem = num % 2 ;
            binaryNo = rem + (int) Math.pow(10,pow);
            pow ++;
            num /=2;
        }
        return  binaryNo;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the binary number  : ");
        int num = input.nextInt();
        int decimalNo = binaryToDecimal(num);
        System.out.println(decimalNo);
    }

}
