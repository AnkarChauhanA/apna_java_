package Functions_Methods;

public class BinaryToDecimal{
    public static void   decimalToBinary(int num ){
        int decimalNumber  = num ;
        int converted =0;
        int pow =0;
        while(num > 0){
            int rem = num % 2;
             converted =  converted  + (int) (rem * Math.pow(10, pow));
             pow++;
             num = num / 2;
        }
        System.out.println(converted);
    }
    public static void main(String[] args) {
        decimalToBinary(5);
    }
}
