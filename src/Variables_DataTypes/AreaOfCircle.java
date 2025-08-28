package Variables_DataTypes;

import java.util.Scanner;
//radius of circle
public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //3.14 * r * 2
        System.out.println("Enter the radius");
        float radius = input.nextFloat();
        float areaOfCircle = 3.14f * radius * radius;
        System.out.println(areaOfCircle);

        int b =(int) 22.99f;
    }
}
