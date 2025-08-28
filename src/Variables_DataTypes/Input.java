package Variables_DataTypes;

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your input");
        int input=sc.nextInt();
        //for words
        String name =sc.next();
        System.out.println("your input is " + input);
        System.out.println("your name is : " + name);
    }
}
