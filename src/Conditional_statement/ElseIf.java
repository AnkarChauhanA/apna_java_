package Conditional_statement;

public class ElseIf {
    public static void main(String[] args) {
        int age =1;
        if(age >=18){
            System.out.println("you can drive");
        }else if (age > 13 && age < 18){
            System.out.println("you cannot drive");
        }else{
            System.out.println("child");
        }
    }
}
