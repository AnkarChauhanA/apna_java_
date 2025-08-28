package Conditional_statement;

public class IfElese {
    public static void main(String[] args) {
        int age = 99;
        if(age > 18){
            System.out.println("elder");
        }if((age > 13) && (age > 20)){
            System.out.println("teen");
        }else{
            System.out.println("baby");
        }
    }
}
