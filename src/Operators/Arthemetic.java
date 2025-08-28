package Operators;

public class Arthemetic {
    public static void main(String[] args) {
        int x=2;
        int y =5;
        int exp1 = (x * y / x);//5
        int exp2 = (x * (y/x));//25
        System.out.println("expression one is : " + exp1);
        System.out.println("expression two is : " + exp2);
    }
}
