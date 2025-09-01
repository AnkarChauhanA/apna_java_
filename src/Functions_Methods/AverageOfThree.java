package Functions_Methods;

public class AverageOfThree {
    public static int  sumOfThree(int a, int b , int c){
        int sum=(a + b + c) / 3;
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumOfThree(2,2,2));
    }
}
