package Functions_Methods;

public class Swap {
    public static void swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("a=" + a);
        System.out.println("b =" + b);
    }
    public static void main(String[] args) {
        int a=5;
        int b=10;
        System.out.println("before swapping");
        System.out.println("a= "+ a + " b = "+ b);
        System.out.println("after swapping : ");
        swap(a,b);
    }
}
