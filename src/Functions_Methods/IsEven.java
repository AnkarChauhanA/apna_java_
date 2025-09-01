package Functions_Methods;

public class IsEven {
    public static boolean isEven(int num){
        if(num% 2 == 0){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        boolean identify=isEven(5);
        if(identify){
            System.out.println("EVEN NUMBER : ");
        }else{
            System.out.println(" odd number  :");
        }
    }
}
